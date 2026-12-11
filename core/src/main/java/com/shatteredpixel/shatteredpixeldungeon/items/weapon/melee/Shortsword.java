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
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.abilities.Cleave;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.abilities.ComboStrike;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.abilities.MeleeAbility;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.abilities.Spike;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class Shortsword extends TypedMeleeWeapon {

	{
		image = ItemSpriteSheet.SHORTSWORD;
		hitSound = Assets.Sounds.HIT_SLASH;
		hitSoundPitch = 1.1f;

		tier = 2;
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
	public MeleeAbility ability(int type) {
		switch (type){
			case 1: default:
				return new Cleave(this, 4, 2);
			case 2:
				return new Spike(this, 9, 2);
			case 3:
				return new ComboStrike(this, 3, 1);
		}
	}
}
