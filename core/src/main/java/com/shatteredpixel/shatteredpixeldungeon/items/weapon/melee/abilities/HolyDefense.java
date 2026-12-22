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
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.FlavourBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.effects.Enchanting;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.TypedMeleeWeapon;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;

public class HolyDefense extends MeleeAbility {
    public HolyDefense(TypedMeleeWeapon weapon, float value, float valueScale) {
        super(weapon, value, valueScale);
    }

    @Override
    public boolean needsTargeting() {
        return false;
    }

    @Override
    public void proc(Hero hero, Integer target) {
        weapon.beforeAbilityUsed(hero, null);
        Buff.prolong(hero, ArmorBuff.class, ArmorBuff.DURATION).value = (int) (value + valueScale* weapon.powerLevel());
        Sample.INSTANCE.play(Assets.Sounds.READ);
        if (hero.belongings.armor() != null) Enchanting.show(hero, hero.belongings.armor());
        hero.sprite.operate(hero.pos);
        hero.spendAndNext(Actor.TICK);
        weapon.afterAbilityUsed(hero);
    }

    @Override
    public Object[] descArgs(boolean isLevelKnown, float power, float fullValue) {
        return new Object[]{
                weapon.name(),
                (int)fullValue
        };
    }

    @Override
    public String abilityStat(float level, int type) {
        return String.valueOf((int)(value + level*valueScale));
    }

    public static class ArmorBuff extends FlavourBuff {

        public static final float DURATION	= 20f;

        {
            type = buffType.POSITIVE;
        }

        public int value;

        @Override
        public int icon() {
            return BuffIndicator.HOLY_ARMOR;
        }

        @Override
        public float iconFadePercent() {
            return Math.max(0, (DURATION - visualcooldown()) / DURATION);
        }

        @Override
        public String desc() {
            return Messages.get(this, "desc", value, dispTurns());
        }

        @Override
        public void detach() {
            super.detach();
            Item.updateQuickslot();
        }

        public void extend(float extension){
            if (cooldown()+extension <= 2*DURATION){
                spend(extension);
            } else {
                postpone(2*DURATION);
            }
        }

        private static final String VALUE = "value";

        @Override
        public void storeInBundle(Bundle bundle) {
            super.storeInBundle(bundle);
            bundle.put(VALUE, value);
        }

        @Override
        public void restoreFromBundle(Bundle bundle) {
            super.restoreFromBundle(bundle);
            value = bundle.getInt(VALUE);
        }
    }
}
