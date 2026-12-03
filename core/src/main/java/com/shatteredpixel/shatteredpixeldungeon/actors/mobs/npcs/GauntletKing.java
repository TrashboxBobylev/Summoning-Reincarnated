/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * Summoning Pixel Dungeon Reincarnated
 * Copyright (C) 2023-2026 Trashbox Bobylev
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.KingsCrown;
import com.shatteredpixel.shatteredpixeldungeon.items.TengusMask;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ClothArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfStrength;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfAttunement;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfUpgrade;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.TypeManager;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.damagesource.DamageSource;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.RatKingSprite;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndGauntletRewards;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndQuest;
import com.watabou.noosa.Game;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Bundle;
import com.watabou.utils.Callback;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class GauntletKing extends NPC {
    {
        spriteClass = RatKingSprite.class;

        properties.add(Property.IMMOVABLE);
    }

    @Override
    public int defenseSkill( Char enemy ) {
        return INFINITE_EVASION;
    }

    @Override
    public void damage(int dmg, DamageSource src ) {
        //do nothing
    }

    @Override
    public boolean add( Buff buff ) {
        return false;
    }

    @Override
    public boolean reset() {
        return true;
    }

    @Override
    public Notes.Landmark landmark() {
        return Notes.Landmark.RAT_KING;
    }

    @Override
    public boolean interact(Char c) {
        sprite.turnTo(pos, Dungeon.hero.pos);

        if (c != Dungeon.hero) {
            return true;
        }

        if (Tracker.intro){
            if (Tracker.blockedConsumable == -2 && Tracker.blockedEquippable == -2){
                Game.runOnRenderThread(new Callback() {
                    @Override
                    public void call() {
                        GameScene.show(new WndQuest(GauntletKing.this, Messages.get(GauntletKing.class, "busy")));
                    }
                });
            } else {
                Game.runOnRenderThread(new Callback() {
                    @Override
                    public void call() {
                        GameScene.show(new WndGauntletRewards());
                    }
                });
            }
        } else {
            String msg1 = Messages.get(this, "intro");

            Game.runOnRenderThread(new Callback() {
                @Override
                public void call() {
                    GameScene.show(new WndQuest(GauntletKing.this, msg1){
                        @Override
                        public void onBackPressed() {
                            super.onBackPressed();

                            Game.runOnRenderThread(new Callback() {
                                @Override
                                public void call() {
                                    GameScene.show(new WndGauntletRewards());
                                }
                            });
                        }
                    });
                }
            });

            Tracker.intro = true;
        }

        return true;
    }

    public static class Tracker {
        private static boolean intro;

        public static ArrayList<Item> consumables = new ArrayList<>();
        public static int blockedConsumable = -1;
        public static ArrayList<Item> equippables = new ArrayList<>();
        public static int blockedEquippable = -1;

        private static final String NODE		= "gauntlet_rat";

        private static final String INTRO       = "intro";
        private static final String BLOCKED_CON = "blocked_con";
        private static final String BLOCKED_EQU = "blocked_equ";
        private static final String CONSUMABLES = "consumables";
        private static final String EQUIPPABLES = "equippables";

        public static void reset(){
            intro = false;
            blockedConsumable = -1;
            blockedEquippable = -1;
            consumables.clear();
            equippables.clear();
        }

        public static void refresh(){
            blockedConsumable = -1;
            blockedEquippable = -1;
            consumables.clear();
            equippables.clear();

            consumables.add(Dungeon.depth % 2 == 0 ? new ScrollOfUpgrade() : new TypeManager());
            consumables.add(Dungeon.depth % 3 == 0 ? new ElixirOfAttunement() : new PotionOfStrength());
            consumables.add((Random.Int(2) == 0 ? Generator.random(Generator.Category.POTION) : Generator.random(Generator.Category.SCROLL)).quantity(2));
            consumables.add((Random.Int(2) == 0 ? Generator.random(Generator.Category.SEED) : Generator.random(Generator.Category.STONE)).quantity(3));
            if (Dungeon.hero.lvl >= 12 && Dungeon.hero.subClass == HeroSubClass.NONE)
                consumables.add(new TengusMask());
            if (Dungeon.hero.lvl >= 20 && Dungeon.hero.armorAbility == null)
                consumables.add(new KingsCrown());

            equippables.add(chooseWeapon());
            equippables.add(chooseArmor());
            equippables.add(Generator.random(Generator.Category.ARTIFACT));
            equippables.add(Random.oneOf(Generator.randomStaff(), Generator.random(Generator.Category.WAND), Generator.random(Generator.Category.MISSILE)));

            for (Item item : consumables){
                item.identify(false);
            }

            for (Item item : equippables){
                item.uncurse();
                item.identify(false);
            }
        }

        private static Weapon chooseWeapon(){
            Weapon baseWeapon = (Weapon) Generator.random(Generator.Category.WEP_T1);
            if (Dungeon.hero.belongings.weapon() != null){
                Bundle bundle = new Bundle();
                Dungeon.hero.belongings.weapon().storeInBundle(bundle);
                baseWeapon.restoreFromBundle(bundle);
            }
            int averageRoll = (baseWeapon.max() - baseWeapon.min()) / 2;

            Weapon newWeapon = Generator.randomWeapon();
            int newAverageRoll = (newWeapon.max() - newWeapon.min()) / 2;
            if ((newAverageRoll > averageRoll || Random.Int(4) == 0) && newWeapon.STRReq() <= Dungeon.hero.STR){
                return newWeapon;
            } else {
                if (Random.Int(2) == 0)
                    baseWeapon.upgrade();
                else
                    baseWeapon.enchant();

                return baseWeapon;
            }
        }

        private static Armor chooseArmor(){
            Armor baseArmor = new ClothArmor();
            if (Dungeon.hero.belongings.armor() != null){
                Bundle bundle = new Bundle();
                Dungeon.hero.belongings.armor().storeInBundle(bundle);
                baseArmor.restoreFromBundle(bundle);
            }

            int averageRoll = (baseArmor.DRMax() - baseArmor.DRMin()) / 2;

            Armor newArmor = Generator.randomArmor();
            int newAverageRoll = (newArmor.DRMax() - newArmor.DRMin()) / 2;
            if ((newAverageRoll > averageRoll || Random.Int(4) == 0) && newArmor.STRReq() <= Dungeon.hero.STR){
                return newArmor;
            } else {
                if (Random.Int(3) == 0)
                    baseArmor.upgrade();
                else
                    baseArmor.inscribe();

                return baseArmor;
            }
        }

        public static void spawnKing(Level level, Room room ) {
            GauntletKing npc = new GauntletKing();
            boolean validPos;
            int tries = 0;
            int dist = 2;
            do {
                validPos = true;
                if (tries > 30 && dist > 0){
                    tries = 0;
                    dist--;
                }
                npc.pos = level.pointToCell(room.random(dist));
                if (npc.pos == level.entrance() || level.solid[npc.pos]){
                    validPos = false;
                }
                for (int i : PathFinder.NEIGHBOURS4){
                    if (level.map[npc.pos+i] == Terrain.DOOR){
                        validPos = false;
                    }
                }
                if (level.traps.get(npc.pos) != null
                        || !level.passable[npc.pos]
                        || level.map[npc.pos] == Terrain.EMPTY_SP){
                    validPos = false;
                }
                tries++;
            } while (!validPos);
            level.mobs.add( npc );

            refresh();
        }

        public static void storeInBundle( Bundle bundle ) {

            Bundle node = new Bundle();

            node.put( INTRO, intro );

            node.put( CONSUMABLES, consumables);
            node.put( BLOCKED_CON, blockedConsumable);

            node.put( EQUIPPABLES, equippables);
            node.put( BLOCKED_EQU, blockedEquippable);

            bundle.put( NODE, node );
        }

        public static void restoreFromBundle( Bundle bundle ) {

            Bundle node = bundle.getBundle( NODE );

            if (node != null) {

                intro = node.getBoolean(INTRO);

                consumables.clear();
                for (Bundlable item : node.getCollection(CONSUMABLES))
                    consumables.add((Item) item);
                blockedConsumable = node.getInt(BLOCKED_CON);

                equippables.clear();
                for (Bundlable item : node.getCollection(EQUIPPABLES))
                    equippables.add((Item) item);
                blockedEquippable = node.getInt(BLOCKED_EQU);
            }
        }
    }
}
