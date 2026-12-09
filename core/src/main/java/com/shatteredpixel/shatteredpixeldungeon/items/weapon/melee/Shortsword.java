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

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.utils.GameMath;

public class Shortsword extends TypedMeleeWeapon {

	{
		image = ItemSpriteSheet.SHORTSWORD;
		hitSound = Assets.Sounds.HIT_SLASH;
		hitSoundPitch = 1.1f;

		tier = 2;
	}

	@Override
	protected int baseChargeUse(Hero hero, Char target){
		if (hero.buff(Sword.CleaveTracker.class) != null){
			return 0;
		} else {
			return 1;
		}
	}

	@Override
	public float min(float lvl, int type) {
		switch (type){
			case 1: return 2 + lvl;
			case 2: return 3 + lvl;
			case 3: return 4 + lvl;
		}
		return 0;
	}

	public float max(float lvl, int type) {
		switch (type){
			case 1: return 15 + lvl*(4);
			case 2: return 13 + lvl*(3);
			case 3: return 15 + lvl*(3);
		}
		return 0;
	}

	@Override
	public int reachFactor(Char owner) {
		int reachFactor = super.reachFactor(owner);
		if (type == 2)
			reachFactor += 1;
		return reachFactor;
	}

	public int STRTypedReq(int type) {
		switch (type){
			case 1: return 12;
			case 2: return 14;
			case 3: return 16;
		}
		return 0;
	}

	public float delayMod(int rank){
		switch (rank){
			case 1: return 1.0f;
			case 2: return 1.0f;
			case 3: return 0.25f;
		}
		return 1f;
	}

	public float accuracyMod(int rank){
		switch (rank){
			case 1: return 1.0f;
			case 2: return 0.9f;
			case 3: return 0.8f;
		}
		return 1f;
	}

	@Override
	public String targetingPrompt() {
		return Messages.get(this, "prompt");
	}

	@Override
    public void duelistAbility(Hero hero, Integer target) {
		if (type == 1) {
			int dmgBoost = augment.damageFactor(4 + buffedLvl()*2);
			Sword.cleaveAbility(hero, target, 1, dmgBoost, this);
		} else if (type == 2){
			int dmgBoost = augment.damageFactor(9 + Math.round(2f*buffedLvl()));
			Spear.spikeAbility(hero, target, 1, dmgBoost, this);
		} else if (type == 3){
			int dmgBoost = augment.damageFactor(3 + buffedLvl());
			Sai.comboStrikeAbility(hero, target, 0, dmgBoost, this);
		}
	}

	@Override
	public String abilityInfo(int type, float power) {
		if (type == 1) {
			float dmgBoost = levelKnown ? 4 + power*2f : 4;
			if (levelKnown) {
				return Messages.get(this, "ability_desc" + type, GameMath.printAverage((int) augment.damageFactor(min(power, type) + dmgBoost), (int) augment.damageFactor(max(power, type) + dmgBoost)));
			} else {
				return Messages.get(this, "typical_ability_desc" + type, GameMath.printAverage((int) (min(0, type) + dmgBoost), (int) (max(0, type) + dmgBoost)));
			}
		} else if (type == 2){
			float dmgBoost = levelKnown ? 9 + 2f*power : 9;
			if (levelKnown){
				return Messages.get(this, "ability_desc" + type, GameMath.printAverage((int) augment.damageFactor(min(power, type)+dmgBoost), (int) augment.damageFactor(max(power, type)+dmgBoost)));
			} else {
				return Messages.get(this, "typical_ability_desc" + type, GameMath.printAverage((int) (min(0, type)+dmgBoost), (int) (max(0, type)+dmgBoost)));
			}
		} else if (type == 3){
			float dmgBoost = levelKnown ? 3 + power : 3;
			if (levelKnown){
				return Messages.get(this, "ability_desc" + type, augment.damageFactor(dmgBoost));
			} else {
				return Messages.get(this, "typical_ability_desc" + type, augment.damageFactor(dmgBoost));
			}
		}
		return super.abilityInfo();
	}

	public String upgradeAbilityStat(float level, int type){
		if (type == 1) {
			int dmgBoost = 4 + Math.round(2f*level);
			return GameMath.printAverage((int) augment.damageFactor(min(level, type) + dmgBoost), (int) augment.damageFactor(max(level, type) + dmgBoost));
		} else if (type == 2){
			int dmgBoost = 9 + Math.round(2f*level);
			return GameMath.printAverage((int) augment.damageFactor(min(level, type)+dmgBoost), (int) augment.damageFactor(max(level, type)+dmgBoost));
		} else if (type == 3){
			return String.valueOf(augment.damageFactor((int)(3 + level)));
		}
		return super.upgradeAbilityStat(level, type);
	}
}
