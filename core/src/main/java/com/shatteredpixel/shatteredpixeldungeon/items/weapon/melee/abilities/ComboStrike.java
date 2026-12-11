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

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Sai;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.TypedMeleeWeapon;

public class ComboStrike extends MeleeAbility {
    public ComboStrike(TypedMeleeWeapon weapon, float value, float valueScale) {
        super(weapon, value, valueScale);
    }

    @Override
    public void proc(Hero hero, Integer target) {
        int dmgBoost = (int) weapon.augment.damageFactor(value + weapon.powerLevel()*valueScale);
        Sai.comboStrikeAbility(hero, target, 0, dmgBoost, weapon);
    }

    @Override
    public Object[] descArgs(boolean isLevelKnown, float power, float fullValue) {
        return new Object[]{
                weapon.name(),
                weapon.augment.damageFactor(fullValue)
        };
    }

    @Override
    public String abilityStat(float level, int type) {
        return String.valueOf(weapon.augment.damageFactor((int)(value + level*valueScale)));
    }
}
