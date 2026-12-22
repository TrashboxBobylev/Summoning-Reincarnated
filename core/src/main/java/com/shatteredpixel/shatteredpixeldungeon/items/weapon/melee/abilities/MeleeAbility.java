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

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.TypedMeleeWeapon;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.watabou.utils.GameMath;

public abstract class MeleeAbility {

    TypedMeleeWeapon weapon;

    float value;
    float valueScale;

    public MeleeAbility(TypedMeleeWeapon weapon, float value, float valueScale){
        this.weapon = weapon;
        this.value = value;
        this.valueScale = valueScale;
    }

    public int baseChargeUse(Hero hero, Char target){
        return 1;
    }

    public boolean needsTargeting(){
        return true;
    }

    public abstract void proc(Hero hero, Integer target);

    public String name(){
        return Messages.get(this, "name");
    }

    public String description(float power){
        float fullValue = weapon.levelKnown ? value + valueScale*power : value;
        if (weapon.levelKnown){
            return Messages.get(this, "desc", descArgs(true, power, fullValue));
        } else {
            return Messages.get(this, "typical_desc", descArgs(false, power, fullValue));
        }
    }

    public Object[] descArgs(boolean isLevelKnown, float power, float fullValue){
        if (isLevelKnown) {
            return new Object[]{
                    weapon.name(),
                    GameMath.printAverage(
                            (int) weapon.augment.damageFactor(weapon.min(power, weapon.type()) + fullValue),
                            (int) weapon.augment.damageFactor(weapon.max(power, weapon.type()) + fullValue)
                    )
            };
        } else {
            return new Object[]{
                    weapon.name(),
                    GameMath.printAverage(
                            (int) (weapon.min(0, weapon.type()) + fullValue),
                            (int) (weapon.max(0, weapon.type()) + fullValue)
                    )
            };
        }
    }

    public String genericInfo(float power, int type) {
        return Messages.get(this, "generic_desc", abilityStat(power, type));
    }

    public String abilityStat(float level, int type){
        int finalValue = (int) (value + Math.round(level*valueScale));
        return GameMath.printAverage((int) weapon.augment.damageFactor(weapon.min(level, type) + finalValue), (int) weapon.augment.damageFactor(weapon.max(level, type) + finalValue));
    }
}
