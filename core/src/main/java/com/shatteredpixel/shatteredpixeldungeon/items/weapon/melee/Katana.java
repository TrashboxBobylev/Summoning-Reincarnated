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
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.effects.Wound;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.abilities.Lunge;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.abilities.MeleeAbility;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.abilities.SlashStorm;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.abilities.XSlash;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.ShadowCaster;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.noosa.Group;
import com.watabou.utils.Point;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class Katana extends TypedMeleeWeapon {

	{
		image = ItemSpriteSheet.KATANA;
		hitSound = Assets.Sounds.HIT_SLASH;
		hitSoundPitch = 1.1f;

		tier = 4;
	}

	@Override
	public float min(float lvl, int type) {
		switch (type){
			case 1: return 4 + lvl;
			case 2:
				float dmg = 4 + lvl;
				dmg *= 1f/(delayFactor(Dungeon.hero));
				dmg /= augment.damageFactor(1f);
				return dmg;
			case 3: return 6 + lvl*2;
		}
		return 0;
	}

	public float max(float lvl, int type) {
		switch (type){
			case 1: return 20 + lvl*(5);
			case 2:
				float dmg = 18 + lvl*(5);
				dmg *= 1f/(delayFactor(Dungeon.hero));
				dmg /= augment.damageFactor(1f);
				return dmg;
			case 3: return 15 + lvl*(4);
		}
		return 0;
	}

	@Override
	public float accuracyMod(int rank) {
		switch (rank){
			case 2:
				float modifier = delayFactor(Dungeon.hero) - 1f;
				if (modifier > 0){
					modifier = Math.abs(modifier) * 1.5f;
				} else {
					modifier *= 2/3f;
				}
				return 1f + modifier;
		}
		return super.accuracyMod(rank);
	}

	@Override
	public MeleeAbility ability(int type) {
		switch (type){
			case 1: default:
				return new Lunge(this, 8f, 2f);
			case 2:
				return new XSlash(this, 4f, 2f);
			case 3:
				return new SlashStorm(this, 3f, 0.75f);
		}
    }

	@Override
	public int defenseFactor( Char owner ) {
		if (type() == 1)
			return 3;	//3 extra defence
		return super.defenseFactor(owner);
	}

	public static void performSlash(Char owner, Weapon weapon, Char target){
		if (!(weapon instanceof Katana && ((Katana) weapon).type() == 3)){
			return;
		}

		ArrayList<Char> affected = new ArrayList<>();
		boolean[] FOV = new boolean[Dungeon.level.length()];
		Point c = Dungeon.level.cellToPoint(target == null ? owner.pos : target.pos);
		ShadowCaster.castShadow(c.x, c.y, Dungeon.level.width(), FOV, Dungeon.level.losBlocking, 4);

		for (int i = 0; i < FOV.length; i++) {
			if (FOV[i]) {
				Char ch = Actor.findChar(i);
				if (ch != null && ch.alignment == Char.Alignment.ENEMY){
					affected.add(ch);
				}
			}
		}

		if (affected.size() > 1 && target != null && target.isAlive()){
			affected.remove(target);
		}

		Char theChosenOne = Random.element(affected);
		if (theChosenOne != null) {
			KatanaWound.hit(theChosenOne.pos, 45, 0xf2e153);
			owner.attack(theChosenOne, 0.5f, 0f, 1);
		}
	}

	public static class KatanaWound extends Wound {
		int color;

		@Override
		public void update() {
			super.update();

			hardlight(color);
		}

		public static void hit(int pos, float angle, int color ) {
			Group parent = Dungeon.hero.sprite.parent;
			KatanaWound w = (KatanaWound)parent.recycle( KatanaWound.class );
			parent.bringToFront( w );
			w.reset( pos );
			w.angle = angle;
			w.color = color;
		}
	}
}
