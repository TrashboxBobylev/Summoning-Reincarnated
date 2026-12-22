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

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.abilities;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invisibility;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MeleeWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.TypedMeleeWeapon;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.ui.AttackIndicator;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Callback;
import com.watabou.utils.GameMath;

public class XSlash extends MeleeAbility {

    public XSlash(TypedMeleeWeapon weapon, float value, float valueScale) {
        super(weapon, value, valueScale);
    }

    @Override
    public void proc(Hero hero, Integer target) {
        int dmgBoost = (int) weapon.augment.damageFactor(value + weapon.powerLevel()*valueScale);
        executeAbility(hero, target, 0.5f, dmgBoost, weapon);
    }

    public static void executeAbility(Hero hero, Integer target, float dmgMulti, int dmgBoost, MeleeWeapon wep){
        if (target == null) {
            return;
        }

        Char enemy = Actor.findChar(target);
        if (enemy == null || enemy == hero || hero.isCharmedBy(enemy) || !Dungeon.level.heroFOV[target]) {
            GLog.w(Messages.get(wep, "ability_no_target"));
            return;
        }

        hero.belongings.abilityWeapon = wep;
        if (!hero.canAttack(enemy)){
            GLog.w(Messages.get(wep, "ability_target_range"));
            hero.belongings.abilityWeapon = null;
            return;
        }
        hero.belongings.abilityWeapon = null;

        hero.sprite.attack(enemy.pos, new Callback() {
            @Override
            public void call() {
                wep.beforeAbilityUsed(hero, enemy);
                AttackIndicator.target(enemy);
                if (hero.attack(enemy, dmgMulti, dmgBoost, Char.INFINITE_ACCURACY)){
                    Sample.INSTANCE.play(Assets.Sounds.HIT_STRONG);
                }

                Invisibility.dispel();

                if (!enemy.isAlive()){
                    hero.spendAndNext(hero.attackDelay());
                    wep.onAbilityKill(hero, enemy);
                    wep.afterAbilityUsed(hero);
                } else {
                    hero.sprite.attack(enemy.pos, new Callback() {
                        @Override
                        public void call() {
                            AttackIndicator.target(enemy);
                            if (hero.attack(enemy, dmgMulti, dmgBoost, Char.INFINITE_ACCURACY)){
                                Sample.INSTANCE.play(Assets.Sounds.HIT_STRONG);
                            }
                            if (!enemy.isAlive())
                                wep.onAbilityKill(hero, enemy);

                            hero.spendAndNext(hero.attackDelay());
                            wep.afterAbilityUsed(hero);
                        }
                    });
                }
            }
        });
    }

    public Object[] descArgs(boolean isLevelKnown, float power, float fullValue){
        if (isLevelKnown) {
            return new Object[]{
                    weapon.name(),
                    GameMath.printAverage(
                            (int) weapon.augment.damageFactor(weapon.min(power, weapon.type())/2 + fullValue),
                            (int) weapon.augment.damageFactor(weapon.max(power, weapon.type())/2 + fullValue)
                    )
            };
        } else {
            return new Object[]{
                    weapon.name(),
                    GameMath.printAverage(
                            (int) (weapon.min(0, weapon.type())/2 + fullValue),
                            (int) (weapon.max(0, weapon.type())/2 + fullValue)
                    )
            };
        }
    }

    public String abilityStat(float level, int type){
        int finalValue = (int) (value + Math.round(level*valueScale));
        return GameMath.printAverage((int) weapon.augment.damageFactor(weapon.min(level, type)/2 + finalValue), (int) weapon.augment.damageFactor(weapon.max(level, type)/2 + finalValue));
    }
}
