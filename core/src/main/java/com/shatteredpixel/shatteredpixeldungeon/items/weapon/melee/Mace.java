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
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfMagicMissile;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.abilities.HeavyBlow;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.abilities.HolyDefense;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.abilities.MeleeAbility;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.abilities.RecklessStrike;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Random;

public class Mace extends TypedMeleeWeapon {

	{
		image = ItemSpriteSheet.MACE;
		hitSound = Assets.Sounds.HIT_CRUSH;
		hitSoundPitch = 1f;

		tier = 3;
		ACC = 1.28f; //28% boost to accuracy
	}

	@Override
	public float min(float lvl, int type) {
		switch (type){
			case 1: return 4 + lvl;
			case 2: return 2 + lvl*2;
			case 3: return 1 + lvl;
		}
		return 0;
	}

	public float max(float lvl, int type) {
		switch (type){
			case 1: return 16 + lvl*(5);
			case 2: return 16 + lvl*(5);
			case 3: return 8 + lvl*2.5f;
		}
		return 0;
	}

	public float accuracyMod(int rank){
		switch (rank){
			case 1: return 1.28f;
			case 2: return 1.0f;
			case 3: return 2.0f;
		}
		return 1f;
	}

	@Override
	public int damageRoll(Char owner) {
		int damageRoll = super.damageRoll(owner);
		if (type() == 2){
			damageRoll += owner.drRoll()/3;
		}
		return damageRoll;
	}

	@Override
	public int proc(Char attacker, Char defender, int damage) {
		if (type() == 3){
			Sample.INSTANCE.play(Assets.Sounds.HIT_MAGIC, 1, Random.Float(0.87f, 1.15f));
			int dmg = super.proc(attacker, defender, damage);
			defender.damage(dmg, new WandOfMagicMissile());
			return 0;
		}
		return super.proc(attacker, defender, damage);
	}

	@Override
	public MeleeAbility ability(int type) {
		switch (type){
			case 1: default:
				return new HeavyBlow(this, 5, 1.5f);
			case 2:
				return new RecklessStrike(this, 5, 1.5f);
			case 3:
				return new HolyDefense(this, 2, 0.75f);
		}
	}
}
