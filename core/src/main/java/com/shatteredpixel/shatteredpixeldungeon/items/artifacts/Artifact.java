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

package com.shatteredpixel.shatteredpixeldungeon.items.artifacts;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Blindness;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicImmune;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroPerk;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.GuidingLight;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.KindofMisc;
import com.shatteredpixel.shatteredpixeldungeon.items.TypedItem;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEnergy;
import com.shatteredpixel.shatteredpixeldungeon.levels.VaultLevel;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

import java.util.ArrayList;
import java.util.List;

public class Artifact extends KindofMisc implements TypedItem {

	protected Buff passiveBuff;
	protected Buff activeBuff;

	//level is used internally to track upgrades to artifacts, size/logic varies per artifact.
	//already inherited from item superclass
	//exp is used to count progress towards levels for some artifacts
	protected int exp = 0;
	//levelCap is the artifact's maximum level
	protected int levelCap = 0;

	//the current artifact charge
	protected int charge = 0;
	//the build towards next charge, usually rolls over at 1.
	//better to keep charge as an int and use a separate float than casting.
	protected float partialCharge = 0;
	//the maximum charge, varies per artifact, not all artifacts use this.
	protected int chargeCap = 0;

	//used by some artifacts to keep track of duration of effects or cooldowns to use.
	protected int cooldown = 0;

	@Override
	public boolean doEquip( final Hero hero ) {

		if ((hero.belongings.artifact != null && hero.belongings.artifact.getClass() == this.getClass())
				|| (hero.belongings.misc != null && hero.belongings.misc.getClass() == this.getClass())
				|| (hero.belongings.artifact2 != null && hero.belongings.artifact2.getClass() == this.getClass())){

			GLog.w( Messages.get(Artifact.class, "cannot_wear_two") );
			return false;

		} else {

			//standard artifacts cannot be used inside the vault, mainly to prevent exploits with temp vault inventory
			if (Dungeon.level instanceof VaultLevel && !unique){
				GLog.w( Messages.get(Artifact.class, "cannot_wear_vault") );
				return false;
			}

			if (super.doEquip( hero )){

				identify();
				return true;

			} else {

				return false;

			}

		}

	}

	public void activate( Char ch ) {
		if (passiveBuff != null){
			if (passiveBuff.target != null) passiveBuff.detach();
			passiveBuff = null;
		}
		passiveBuff = passiveBuff();
		passiveBuff.attachTo(ch);
	}

	@Override
	public boolean doUnequip( Hero hero, boolean collect, boolean single ) {
		if (super.doUnequip( hero, collect, single )) {

			if (passiveBuff != null) {
				if (passiveBuff.target != null) passiveBuff.detach();
				passiveBuff = null;
			}

			return true;

		} else {

			return false;

		}
	}

	@Override
	public boolean isUpgradable() {
		return false;
	}

	int type = 1;

	@Override
	public int type() {
		return type;
	}

	@Override
	public void type(int type) {
		this.type = type;
	}

	@Override
	public boolean canHaveLevels() {
		return true;
	}

	@Override
	public int visiblyUpgraded() {
		return levelKnown ? Math.round((level()*10)/(float)levelCap): 0;
	}

	@Override
	public int buffedVisiblyUpgraded() {
		int level = visiblyUpgraded();
		if (Dungeon.hero != null && Dungeon.hero.buff(HeroPerk.ArtifactBoostBuff.class) != null)
			level = Math.min(levelCap+1, level+1);
		return level;
	}

	@Override
	public int buffedLvl() {
		//level isn't affected by most buffs/debuffs
		int level = level();
		if (Dungeon.hero != null && Dungeon.hero.buff(HeroPerk.ArtifactBoostBuff.class) != null)
			level = Math.min(levelCap+1, level+1);
		return level;
	}

	//transfers upgrades from another artifact, transfer level will equal the displayed level
	public void transferUpgrade(int transferLvl) {
		upgrade(Math.round((transferLvl*levelCap)/10f));
	}

	public void resetForTrinity(int visibleLevel){
		level(Math.round((visibleLevel*levelCap)/10f));
		exp = Integer.MIN_VALUE; //ensures no levelling
		charge = chargeCap;
		cooldown = 0;
	}

	public static void artifactProc(Char target, int artifLevel, int chargesUsed){
		if (target.buff(GuidingLight.Illuminated.class) != null) {
			target.buff(GuidingLight.Illuminated.class).detach();
			target.damage(5+Dungeon.hero.lvl, GuidingLight.INSTANCE);
		}

		if (target.alignment != Char.Alignment.ALLY
				&& Dungeon.hero.heroClass != HeroClass.CLERIC
				&& Dungeon.hero.hasTalent(Talent.SEARING_LIGHT)
				&& Dungeon.hero.buff(Talent.SearingLightCooldown.class) == null){
			Buff.affect(target, GuidingLight.Illuminated.class);
			Buff.affect(Dungeon.hero, Talent.SearingLightCooldown.class, 20f);
		}

		if (target.alignment != Char.Alignment.ALLY
				&& Dungeon.hero.heroClass != HeroClass.CLERIC
				&& Dungeon.hero.hasTalent(Talent.SUNRAY)){
			// 15/25% chance
			if (Random.Int(20) < 1 + 2*Dungeon.hero.pointsInTalent(Talent.SUNRAY)){
				Buff.prolong(target, Blindness.class, 4f);
			}
		}
	}

	public String desc() {
		return getTypeBasedString("desc", type());
	}

	@Override
	public String info() {
		String info = super.info();
		if (cursed && cursedKnown && !isEquipped( Dungeon.hero )) {
			info += "\n\n" + Messages.get(Artifact.class, "curse_known");
			
		} else if (!isIdentified() && cursedKnown && !isEquipped( Dungeon.hero)) {
			info += "\n\n" + Messages.get(Artifact.class, "not_cursed");
			
		}

		info += reinforceCooldownDescription();

		return info;
	}

	@Override
	public String status() {
		
		//if the artifact isn't IDed, or is cursed, don't display anything
		if (!isIdentified() || cursed){
			return null;
		}

		//display the current cooldown
		if (cooldown != 0)
			return Messages.format( "%d", cooldown );

		//display as percent
		if (chargeCap == 100)
			return Messages.format( "%d%%", charge );

		//display as #/#
		if (chargeCap > 0)
			return Messages.format( "%d/%d", charge, chargeCap );

		//if there's no cap -
		//- but there is charge anyway, display that charge
		if (charge != 0)
			return Messages.format( "%d", charge );

		//otherwise, if there's no charge, return null.
		return null;
	}

	// ensure that artifacts spawn with different types
	public static ArrayList<ImmutablePair<Class<? extends Artifact>, Integer>> artifactTypes = new ArrayList<>();

	@Override
	public Item random() {
		//always +0

		ArrayList<Integer> possibleTypes = new ArrayList<>(List.of(1, 2, 3));
		for (Pair<Class<? extends Artifact>, Integer> artifact : artifactTypes) {
			if (artifact.getKey().equals(getClass()))
				possibleTypes.remove(artifact.getValue());
		}
		if (possibleTypes.isEmpty())
			type(Random.Int(1, 4));
		else {
			int chosenType = Random.element(possibleTypes);
			type(chosenType);
			artifactTypes.add(new ImmutablePair<>(getClass(), chosenType));
		}
		
		//30% chance to be cursed
		if (Random.Float() < 0.3f) {
			cursed = true;
		}
		return this;
	}

	@Override
	public int value() {
		int price = 100;
		if (level() > 0)
			price += 20*visiblyUpgraded();
		if (cursed && cursedKnown) {
			price /= 2;
		}
		if (price < 1) {
			price = 1;
		}
		return price;
	}


	protected ArtifactBuff passiveBuff() {
		return null;
	}

	protected ArtifactBuff activeBuff() {return null; }
	
	public void charge(Hero target, float amount){
		//do nothing by default;
	}

	public static float rechargeSpeedMultiplier(Char target){
		float multiplier = 1f;

		multiplier *= RingOfEnergy.rechargeSpeedMultiplier(target);

		if (target instanceof Hero
				&& ((Hero) target).heroClass != HeroClass.ROGUE
				&& ((Hero) target).hasTalent(Talent.LIGHT_CLOAK)){
			multiplier *= 1f + (0.2f * ((Hero) target).pointsInTalent(Talent.LIGHT_CLOAK)/3f);
		}

		return multiplier;
	}

	public class ArtifactBuff extends Buff {

		@Override
		public boolean attachTo( Char target ) {
			if (super.attachTo( target )) {
				//if we're loading in and the hero has partially spent a turn, delay for 1 turn
				if (target instanceof Hero && Dungeon.hero == null && cooldown() == 0 && target.cooldown() > 0) {
					spend(TICK);
				}
				return true;
			}
			return false;
		}

		public int itemLevel() {
			return level();
		}

		public int itemType() {
			return type();
		}

		public boolean isCursed() {
			return target.buff(MagicImmune.class) == null && cursed;
		}

		public void charge(Hero target, float amount){
			Artifact.this.charge(target, amount);
		}

	}
	
	private static final String EXP = "exp";
	private static final String CHARGE = "charge";
	private static final String PARTIALCHARGE = "partialcharge";
	private static final String CHARGE_CAP = "charge_cap";
	private static final String TYPE = "rank";

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle(bundle);
		bundle.put( EXP , exp );
		bundle.put( CHARGE , charge );
		bundle.put( CHARGE_CAP , chargeCap );
		bundle.put( PARTIALCHARGE , partialCharge );
		bundle.put( TYPE , type );
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle(bundle);
		exp = bundle.getInt( EXP );
		if (bundle.contains(CHARGE_CAP) ) {
			chargeCap = bundle.getInt( CHARGE_CAP );
		}
		if (chargeCap > 0)  charge = Math.min( chargeCap, bundle.getInt( CHARGE ));
		else                charge = bundle.getInt( CHARGE );
		partialCharge = bundle.getFloat( PARTIALCHARGE );
		if (bundle.contains(TYPE))
			type = bundle.getInt(TYPE);
	}

	private static final String ARTIFACT_TYPE_KEYS = "artifacttypes_keys";
	private static final String ARTIFACT_TYPE_VALUES = "artifacttypes_values";

	public static void storeTypeUniqueness(Bundle bundle){
		bundle.put(ARTIFACT_TYPE_KEYS, artifactTypes.stream().map(ImmutablePair::getLeft).toArray(Class[]::new));
		bundle.put(ARTIFACT_TYPE_VALUES, artifactTypes.stream().map(ImmutablePair::getRight).mapToInt(Integer::intValue).toArray());
	}

	public static void restoreTypeUniqueness(Bundle bundle){
		artifactTypes.clear();
		if (bundle.contains(ARTIFACT_TYPE_KEYS)) {

			Class[] classes = bundle.getClassArray(ARTIFACT_TYPE_KEYS);
			int[] types = bundle.getIntArray(ARTIFACT_TYPE_VALUES);

			for (int i = 0; i < classes.length; i++) {
				artifactTypes.add(new ImmutablePair<Class<? extends Artifact>, Integer>(classes[i], types[i]));
			}
		}
	}
}
