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

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Conducts;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Gravery;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Adrenaline;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AllyBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Amok;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ArtifactRecharge;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AscensionChallenge;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ChampionEnemy;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Charm;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Chungus;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Corruption;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Dread;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Empowered;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.GreaterHaste;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invisibility;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.LockedFloor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ManaEmpower;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MindVision;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MonkEnergy;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Preparation;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Regeneration;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Sleep;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.SoulMark;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.SwarmIntelTracker;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Terror;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.powers.ArmoredShielding;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroPerk;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.cleric.PowerOfMany;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.duelist.Feint;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.rogue.ShadowClone;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.GuidingLight;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.Stasis;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.minions.Minion;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.DirectableAlly;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.EffectTarget;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.GoatClone;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.CharacterizedCell;
import com.shatteredpixel.shatteredpixeldungeon.effects.FloatingText;
import com.shatteredpixel.shatteredpixeldungeon.effects.MagicMissile;
import com.shatteredpixel.shatteredpixeldungeon.effects.Surprise;
import com.shatteredpixel.shatteredpixeldungeon.effects.Wound;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.ShadowParticle;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.items.Honeypot;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.CloakOfShadows;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.HornOfPlenty;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.MasterThievesArmband;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.MirrorOfFates;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.SkeletonKey;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TalismanOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TimekeepersHourglass;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.cloakglyphs.Silent;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.WornKey;
import com.shatteredpixel.shatteredpixeldungeon.items.magic.ManaSource;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.ExoticPotion;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfWealth;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRecharging;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ExoticScroll;
import com.shatteredpixel.shatteredpixeldungeon.items.staffs.Staff;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfAggression;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ExoticCrystals;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ShardOfOblivion;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.CursedWand;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.SpiritBow;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Grim;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Lucky;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MissileWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Tomahawk;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.darts.Dart;
import com.shatteredpixel.shatteredpixeldungeon.journal.Bestiary;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.VaultLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.Chasm;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.Trap;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.damagesource.DamageProperty;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.damagesource.DamageSource;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.plants.Swiftthistle;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.Game;
import com.watabou.noosa.audio.Sample;
import com.watabou.noosa.tweeners.AlphaTweener;
import com.watabou.utils.Bundle;
import com.watabou.utils.GameMath;
import com.watabou.utils.PathFinder;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

import static com.shatteredpixel.shatteredpixeldungeon.Dungeon.hero;

public abstract class Mob extends Char {

	{
		actPriority = MOB_PRIO;
		
		alignment = Alignment.ENEMY;
	}

	public AiState SLEEPING     = new Sleeping();
	public AiState HUNTING		= new Hunting();
	public AiState INVESTIGATING= new Investigating();
	public AiState WANDERING	= new Wandering();
	public AiState FLEEING		= new Fleeing();
	public AiState PASSIVE		= new Passive();
	public AiState state = SLEEPING;
	
	public Class<? extends CharSprite> spriteClass;
	
	protected int target = -1;
	
	public int defenseSkill = 0;
	
	public int EXP = 1;
	public int maxLvl = Hero.getMaxLevel() -1;
	
	public Char enemy;
	protected int enemyID = -1; //used for save/restore
	public boolean enemySeen;
	protected boolean alerted = false;
	public boolean locked = false;

	public boolean hordeSpawned = false;
	public int hordeHead = -1;

	protected static final float TIME_TO_WAKE_UP = 1f;

	protected boolean firstAdded = true;
	protected void onAdd(){
		if (firstAdded) {
			//modify health for ascension challenge if applicable, only on first add
			float percent = HP / (float) HT;
			HT = Math.round(HT * AscensionChallenge.statModifier(this));
			HP = Math.round(HT * percent);
			if (Dungeon.mode == Dungeon.GameMode.BLITZ)
				EXP *= 1.5f;
			if (Dungeon.mode == Dungeon.GameMode.LOL)
				maxLvl = 1_000_000;
			firstAdded = false;
		}
	}

	private static final String STATE	= "state";
	private static final String SEEN	= "seen";
	private static final String TARGET	= "target";
	private static final String MAX_LVL	= "max_lvl";

	private static final String ENEMY_ID	= "enemy_id";
	private static final String HORDE_HEAD = "hordeHead";
	private static final String HORDE_SPAWNED = "hordeSpawned";

	private static final String SWARM_TIME = "swarm_time";

	//for stealth gameplay
	private static final String USING_STEALTH = "using_stealth";
	private static final String INVEST_TURNS = "invest_turns";
	private static final String WANDER_POSITIONS = "wander_positions";
	private static final String WANDER_POS_IDX = "wander_pos_idx";

	@Override
	public void storeInBundle( Bundle bundle ) {
		
		super.storeInBundle( bundle );

		if (state == SLEEPING) {
			bundle.put( STATE, Sleeping.TAG );
		} else if (state == WANDERING) {
			bundle.put( STATE, Wandering.TAG );
		} else if (state == INVESTIGATING) {
			bundle.put( STATE, Investigating.TAG );
		} else if (state == HUNTING) {
			bundle.put( STATE, Hunting.TAG );
		} else if (state == FLEEING) {
			bundle.put( STATE, Fleeing.TAG );
		} else if (state == PASSIVE) {
			bundle.put( STATE, Passive.TAG );
		}
		bundle.put( SEEN, enemySeen );
		bundle.put( TARGET, target );
		bundle.put( MAX_LVL, maxLvl );

		if (enemy != null) {
			bundle.put(ENEMY_ID, enemy.id() );
		}

		bundle.put( HORDE_HEAD, hordeHead);
		bundle.put( HORDE_SPAWNED, hordeSpawned);

		bundle.put(SWARM_TIME, timeSeenAt);

		bundle.put( USING_STEALTH, usingStealthGamePlay );
		if (usingStealthGamePlay){
			bundle.put(INVEST_TURNS, investigatingTurns);
			if (wanderPositions != null) {
				bundle.put(WANDER_POSITIONS, wanderPositions);
				bundle.put(WANDER_POS_IDX, wanderPosIdx);
			}
		}
	}
	
	@Override
	public void restoreFromBundle( Bundle bundle ) {
		
		super.restoreFromBundle( bundle );

		if (bundle.getBoolean(USING_STEALTH)) {
			activateSteathGameplayBehaviour();

			investigatingTurns = bundle.getInt(INVEST_TURNS);
			if (bundle.contains(WANDER_POSITIONS)) {
				wanderPositions = bundle.getIntArray(WANDER_POSITIONS);
				wanderPosIdx = bundle.getInt(WANDER_POS_IDX);
			}
		}

		String state = bundle.getString( STATE );
		if (state.equals( Sleeping.TAG )) {
			this.state = SLEEPING;
		} else if (state.equals( Wandering.TAG )) {
			this.state = WANDERING;
		} else if (state.equals( Investigating.TAG )) {
			this.state = INVESTIGATING;
		} else if (state.equals( Hunting.TAG )) {
			this.state = HUNTING;
		} else if (state.equals( Fleeing.TAG )) {
			this.state = FLEEING;
		} else if (state.equals( Passive.TAG )) {
			this.state = PASSIVE;
		}

		enemySeen = bundle.getBoolean( SEEN );

		target = bundle.getInt( TARGET );

		maxLvl = bundle.getInt(MAX_LVL);

		if (bundle.contains(ENEMY_ID)) {
			enemyID = bundle.getInt(ENEMY_ID);
		}

		hordeHead = bundle.getInt(HORDE_HEAD);
		hordeSpawned = bundle.getBoolean(HORDE_SPAWNED);

		timeSeenAt = bundle.getFloat( SWARM_TIME );

		//no need to actually save this, must be false
		firstAdded = false;
	}

	//mobs need to remember their targets after every actor is added
	public void restoreEnemy(){
		if (enemyID != -1 && enemy == null) enemy = (Char)Actor.findById(enemyID);
	}
	
	public CharSprite sprite() {
		return Reflection.newInstance(spriteClass);
	}
	
	@Override
	protected boolean act() {
		
		super.act();
		
		boolean justAlerted = alerted;
		alerted = false;
		
		if (justAlerted){
			sprite.showAlert();
		} else {
			sprite.hideAlert();
			sprite.hideLost();
			sprite.hideInvestigate();
		}
		
		if (paralysed > 0) {
			enemySeen = false;
			processSwarmIntel(false);
			spend( TICK );
			return true;
		}

		if (buff(Terror.class) != null || buff(Dread.class) != null ){
			state = FLEEING;
		}

		if (Dungeon.isChallenged(Conducts.Conduct.REGENERATION)){
			Buff.affect(this, Regeneration.class);
		}

		enemy = chooseEnemy();
		
		boolean enemyInFOV = enemy != null && enemy.isAlive() && fieldOfView[enemy.pos] && enemy.invisible <= 0;

		//prevents action, but still updates enemy seen status
		if (buff(Feint.AfterImage.FeintConfusion.class) != null){
			enemySeen = enemyInFOV;
			spend( TICK );
			return true;
		}

		AiState curState = state;
		boolean result = state.act( enemyInFOV, justAlerted );

		//if we just swapped into hunting, this gets processed again
		processSwarmIntel(enemyInFOV && state == curState);

		//for updating hero FOV
		if (buff(PowerOfMany.PowerBuff.class) != null){
			Dungeon.level.updateFieldOfView( this, fieldOfView );
			GameScene.updateFog(pos, viewDistance+(int)Math.ceil(speed()));
		}

		return result;
	}

	public boolean hordeException() {
		return EXP > 0 &&
				!(this instanceof Ghoul) && !(this instanceof Slime) &&
				!(this instanceof Necromancer.NecroSkeleton) &&
				!(this instanceof RipperDemon) &&
				!(this instanceof Swarm) &&
				!Dungeon.isChallenged(Conducts.Conduct.LIMITED_MONSTERS);
	}

	public void doWithHordeHead(MoblikeCallback action){
		if (hordeHead != -1 && Actor.findById(hordeHead) != null){
			Mob hordeHead = (Mob) Actor.findById(Mob.this.hordeHead);
			if (hordeHead.isAlive()){
				action.call(hordeHead);
			}
		}
	}

	public boolean hasHordeHead(){
		if (hordeHead != -1 && Actor.findById(hordeHead) != null){
			Mob hordeHead = (Mob) Actor.findById(Mob.this.hordeHead);
			return hordeHead.isAlive();
		}
		return false;
	}

	public void doWithHordeMinions(MoblikeCallback action){
		if (hordeHead == -1) {
			for (Mob mob : Dungeon.level.mobs.toArray(new Mob[0])) {
				if (mob.id() != id() && mob.hordeHead == id() && mob.alignment == alignment) {
					action.call(mob);
				}
			}
		}
	}

	public void hordeSpawnAttempt(Level level){
		if (!hordeSpawned && hordeException() && (Random.Int(5) == 0 || Dungeon.isChallenged(Conducts.Conduct.HORDES)) && !Dungeon.bossLevel() && alignment == Alignment.ENEMY){

			int hordeSize = Math.min(Dungeon.isChallenged(Conducts.Conduct.HORDES) ? 4 : 3, Random.IntRange(1, Dungeon.depth / (Dungeon.isChallenged(Conducts.Conduct.HORDES) ? 6 : 8)));
			for (int i = 0; i < hordeSize; i++) {

				ArrayList<Integer> candidates = new ArrayList<>();
				for (int n : PathFinder.NEIGHBOURS8) {
					if (level.map[pos+n] != Terrain.DOOR
							&& level.map[pos+n] != Terrain.SECRET_DOOR
							&& level.passable[pos+n]
							&& Actor.findChar(pos + n) == null) {
						candidates.add(pos + n);
					}
				}

				if (!candidates.isEmpty()) {
					Mob child = level.createMob();
					child.hordeHead = this.id();
					child.hordeSpawned = true;
					if (state != SLEEPING) {
						child.state = child.WANDERING;
					}
					child.HP = child.HT = child.HT/2;

					child.pos = Random.element(candidates);
					level.mobs.add(child);
					if (Dungeon.level != null){
						GameScene.add(child);
					}
				}
			}
			if (!properties.contains(Property.BOSS)) HP = HT = HT*2;
		}
		hordeSpawned = true;
	}


	private float timeSeenAt = Float.MAX_VALUE;

	protected void processSwarmIntel( boolean enemyInFOV ){
		if (alignment == Alignment.ENEMY && state == HUNTING
				&& Dungeon.isChallenged(Conducts.Conduct.NINE_CHAL)
				&& enemyInFOV && enemy != null && enemy.alignment == Alignment.ALLY) {

			if (timeSeenAt >= now()){
				timeSeenAt = now()-1; //starts at 2
			}

			int range = swarmAlertRange();
			for (Mob mob : Dungeon.level.mobs) {
				if (mob.alignment == Alignment.ENEMY
						&& mob.paralysed <= 0
						&& Dungeon.level.distance(pos, mob.pos) <= range
						&& mob.state != mob.HUNTING) {
					mob.beckon(	enemy.pos);
				}
			}
			Buff.affect( Dungeon.hero, SwarmIntelTracker.class );
		} else {
			timeSeenAt = Float.MAX_VALUE;
		}
	}

	public int swarmAlertRange(){
		int range = 2*(int)Math.max(now() - timeSeenAt, 0);
		return (int)GameMath.gate(0, range, 12);
	}

	@Override
	public void fixTime(float decrement) {
		if (swarmAlertRange() > 0){
			timeSeenAt -= decrement;
		}
		super.fixTime(decrement);
	}

	//FIXME this is sort of a band-aid correction for allies needing more intelligent behaviour
	protected boolean intelligentAlly = false;

	public boolean canSee(int pos){
		return fieldOfView[pos];
	}

	public ArrayList<Class<? extends Char>> ignoreList(){
		ArrayList<Class<? extends Char>> ignored = new ArrayList<>();
//		ignored.add(SoulFlame.class); not implemented yet
		return ignored;
	}

	public boolean canBeIgnored(Char ch){
		ArrayList<Class<? extends Char>> ignored = ignoreList();
		for (Class<? extends Char> clazz : ignored){
			if (ch.getClass().isAssignableFrom(clazz)) return true;
		}
		if (ch instanceof Minion && ((Minion) ch).state == PASSIVE){
			return true;
		}
		return false;
	}

	public boolean canTargetAlliesAsAlly(){
		return false;
	}

	protected float modifyPriority(Char ch, float priority){
		if (canAttack(ch)) priority *= 2.0f;
		if (ch.buff(Minion.UniversalTargeting.class) != null) priority *= 10f;
		if (ch.buff(ArmoredShielding.class) != null && ch.buff(ArmoredShielding.class).isEmpowered()) priority *= 1000000f;
		return 1f/priority;
	}

	protected Char chooseClosest(HashMap<Char, Float> enemies){
		ArrayList<Char> enemyList = new ArrayList<>(enemies.keySet());
		//go after the closest potential enemy, preferring enemies that can be reached/attacked, and the hero if two are equidistant
		PathFinder.buildDistanceMap(pos, Dungeon.findPassable(this, Dungeon.level.passable, fieldOfView, Dungeon.PATHBLOCK_NORMAL));

		for (Char ch : enemyList){
			float priority = Integer.MAX_VALUE;
			//we aren't trying to move into the target, just toward them
			for (int i : PathFinder.NEIGHBOURS8){
				if (PathFinder.distance[ch.pos+i] < priority){
					priority = (float)PathFinder.distance[ch.pos+i];
				}
			}
			enemies.put(ch, modifyPriority(ch, priority * enemies.get(ch)));
		}

		if (enemies.isEmpty()) return null;

		float max = Collections.max(enemies.values());

		for (Char ch: enemyList){
			if (Float.compare(enemies.get(ch), max) < 0)
				enemies.remove(ch);
		}

        return Random.element(enemyList);
	}

	protected Char chooseEnemy() {

		if (hordeHead != -1 && Actor.findById(hordeHead) != null){
			Mob hordeHead = (Mob) Actor.findById(this.hordeHead);
			if (hordeHead.isAlive()){
				return hordeHead.enemy;
			}
		}

		Dread dread = buff( Dread.class );
		if (dread != null) {
			Char source = (Char)Actor.findById( dread.object );
			if (source != null) {
				return source;
			}
		}

		Terror terror = buff( Terror.class );
		if (terror != null) {
			Char source = (Char)Actor.findById( terror.object );
			if (source != null) {
				return source;
			}
		}
		
		//if we are an alert enemy, auto-hunt a target that is affected by aggression, even another enemy
		if ((alignment == Alignment.ENEMY || buff(Amok.class) != null ) && state != PASSIVE && state != SLEEPING) {
			if (enemy != null && enemy.buff(StoneOfAggression.Aggression.class) != null){
				state = HUNTING;
				return enemy;
			}
			for (Char ch : Actor.chars()) {
				if (ch != this && canSee(ch.pos) &&
						ch.buff(StoneOfAggression.Aggression.class) != null) {
					state = HUNTING;
					return ch;
				}
			}
		}

		if ((Dungeon.hero.buff(CloakOfShadows.cloakStealth.class) != null &&
				Dungeon.hero.buff(CloakOfShadows.cloakStealth.class).glyph() instanceof Silent)
		)
			return null;

		HashMap<Char, Float> enemies = lookForEnemies();

		//find a new enemy if..
		boolean newEnemy = false;
		//we have no enemy, or the current one is dead/missing
		if ( enemy == null || !enemy.isAlive() || !Actor.chars().contains(enemy) || state == WANDERING) {
			newEnemy = true;
		//We are amoked and current enemy is the hero
		} else if (buff( Amok.class ) != null && enemy == Dungeon.hero) {
			newEnemy = true;
		//We are charmed and current enemy is what charmed us
		} else if (buff(Charm.class) != null && buff(Charm.class).object == enemy.id()) {
			newEnemy = true;
			//We are sleeping (rather than preferring existing target, we want to see if anything is closer
		} else if (state == SLEEPING){
			newEnemy = true;
		} else {
			for (Map.Entry<Char, Float> enemy: enemies.entrySet()) {
				if (enemy.getKey() != this.enemy &&
						enemy.getValue() >
								(enemies.containsKey(this.enemy) ? enemies.get(this.enemy) : this.enemy.targetPriority()))
					newEnemy = true;
			}
		}

		//additionally, if we are an ally, find a new enemy if...
		if (!newEnemy && alignment == Alignment.ALLY){
			//current enemy is also an ally
			if (enemy.alignment == Alignment.ALLY && !canTargetAlliesAsAlly()){
				newEnemy = true;
			//current enemy is invulnerable
			} else if (enemy.isInvulnerable(getClass())){
				newEnemy = true;
			}
		}

		if ( newEnemy ) {
			//neutral characters in particular do not choose enemies.
			if (enemies.isEmpty()){
				return null;
			} else {
				return chooseClosest(enemies);
			}

		} else
			return enemy;
	}

	private HashMap<Char, Float> lookForEnemies() {
		HashMap<Char, Float> enemies = new HashMap<>();

		//if we are amoked...
		if ( buff(Amok.class) != null) {
			//try to find an enemy mob to attack first.
			for (Mob mob : Dungeon.level.mobs.toArray(new Mob[0]))
				if (mob.alignment == Alignment.ENEMY && mob != this
						&& canSee(mob.pos) && mob.invisible <= 0 && !canBeIgnored(mob)) {
					enemies.put(mob, mob.targetPriority());
				}

			if (enemies.isEmpty()) {
				//try to find ally mobs to attack second.
				for (Mob mob : Dungeon.level.mobs.toArray(new Mob[0]))
					if (mob.alignment == Alignment.ALLY && mob != this
							&& canSee(mob.pos) && mob.invisible <= 0 && !canBeIgnored(mob)) {
						enemies.put(mob, mob.targetPriority());
					}

				if (enemies.isEmpty()) {
					//try to find the hero third
					if (canSee(Dungeon.hero.pos) && Dungeon.hero.invisible <= 0) {
						enemies.put(Dungeon.hero, Dungeon.hero.targetPriority());
					}
				}
			}

		//if we are an ally...
		} else if ( alignment == Alignment.ALLY) {
			//look for hostile mobs to attack
			for (Mob mob : Dungeon.level.mobs.toArray(new Mob[0]))
				if (mob.alignment == Alignment.ENEMY && canSee(mob.pos)
						&& mob.invisible <= 0 && !mob.isInvulnerable(getClass()))
					//do not target passive mobs
					//intelligent allies also don't target mobs which are wandering or asleep
					//unless they are aggressive minions
					if (mob.state != mob.PASSIVE &&
							(!intelligentAlly || (mob.state != mob.SLEEPING && mob.state != mob.WANDERING)
									|| !(this instanceof Minion && ((Minion) this).behaviorType == Minion.BehaviorType.AGGRESSIVE))) {
						enemies.put(mob, mob.targetPriority());
					}
		}
		//if we are an enemy or can target allies...
		if (alignment == Alignment.ENEMY || canTargetAlliesAsAlly()) {
			//look for ally mobs to attack
			for (Mob mob : Dungeon.level.mobs.toArray(new Mob[0]))
				if (mob.alignment == Alignment.ALLY && canSee(mob.pos) && mob.invisible <= 0) {
					//we are neutral to minions, unless they are attacking everything or we have to pass through them
					if (mob instanceof Minion && !canTargetAlliesAsAlly()){
						if (((Minion) mob).behaviorType == Minion.BehaviorType.AGGRESSIVE){
							enemies.put(mob, mob.targetPriority());
						} else if (buff(((Minion) mob).behaviorType.buffType) != null || buff(Minion.UniversalTargeting.class) != null){
							enemies.put(mob, mob.targetPriority());
						} else {
							enemies.put(mob, mob.targetPriority()/100f);
						}
					} else {
						enemies.put(mob, mob.targetPriority());
					}
				}

			//and look for the hero
			if (canSee(Dungeon.hero.pos) && Dungeon.hero.invisible <= 0) {
				enemies.put(Dungeon.hero, Dungeon.hero.targetPriority());
			}

		}

		//do not target anything that's charming us
		Charm charm = buff( Charm.class );
		if (charm != null){
			Char source = (Char)Actor.findById( charm.object );
			if (source != null && enemies.containsKey(source) && enemies.size() > 1){
				enemies.remove(source);
			}
		}
		return enemies;
	}

	@Override
	public boolean add( Buff buff ) {
		if (super.add( buff )) {
			if (buff instanceof Amok || buff instanceof AllyBuff) {
				state = HUNTING;
			} else if (buff instanceof Terror || buff instanceof Dread) {
				state = FLEEING;
			} else if (buff instanceof Sleep) {
				state = SLEEPING;
				postpone(Sleep.SWS);
			}
			return true;
		}
		return false;
	}
	
	@Override
	public boolean remove( Buff buff ) {
		if (super.remove( buff )) {
			if (state == FLEEING && ((buff instanceof Terror && buff(Dread.class) == null)
					|| (buff instanceof Dread && buff(Terror.class) == null))) {
				if (enemySeen) {
					sprite.showStatus(CharSprite.WARNING, Messages.get(this, "rage"));
					state = HUNTING;
				} else {
					state = WANDERING;
				}
			}
			return true;
		}
		return false;
	}
	
	protected boolean canAttack( Char enemy ) {
		if (Dungeon.level.adjacent( pos, enemy.pos )){
			return true;
		}
		for (ChampionEnemy buff : buffs(ChampionEnemy.class)){
			if (buff.canAttackWithExtraReach( enemy )){
				return true;
			}
		}
		return false;
	}

	protected boolean getCloser( int target ) {
		
		if (rooted || target == pos || !Dungeon.level.insideMap(target)) {
			return false;
		}

		int step = -1;

		if (Dungeon.level.adjacent( pos, target )) {

			path = null;

			if (cellIsPathable(target)) {
				step = target;
			}

		} else {

			boolean newPath = false;
			float longFactor = state == WANDERING ? 2f : 1.33f;
			//scrap the current path if it's empty, no longer connects to the current location
			//or if it's quite inefficient and checking again may result in a much better path
			//mobs are much more tolerant of inefficient paths if wandering
			if (path == null || path.isEmpty()
					|| !Dungeon.level.adjacent(pos, path.getFirst())
					|| path.size() > longFactor*Dungeon.level.distance(pos, target))
				newPath = true;
			else if (path.getLast() != target) {
				//if the new target is adjacent to the end of the path, adjust for that
				//rather than scrapping the whole path.
				if (Dungeon.level.adjacent(target, path.getLast())) {
					int last = path.removeLast();

					if (path.isEmpty()) {

						//shorten for a closer one
						if (Dungeon.level.adjacent(target, pos)) {
							path.add(target);
						//extend the path for a further target
						} else {
							path.add(last);
							path.add(target);
						}

					} else {
						//if the new target is simply 1 earlier in the path shorten the path
						if (path.getLast() == target) {

						//if the new target is closer/same, need to modify end of path
						} else if (Dungeon.level.adjacent(target, path.getLast())) {
							path.add(target);

						//if the new target is further away, need to extend the path
						} else {
							path.add(last);
							path.add(target);
						}
					}

				} else {
					newPath = true;
				}

			}

			//checks if the next cell along the current path can be stepped into
			if (!newPath) {
				int nextCell = path.removeFirst();
				if (!cellIsPathable(nextCell)) {

					newPath = true;
					//If the next cell on the path can't be moved into, see if there is another cell that could replace it
					if (!path.isEmpty()) {
						for (int i : PathFinder.NEIGHBOURS8) {
							if (Dungeon.level.adjacent(pos, nextCell + i) && Dungeon.level.adjacent(nextCell + i, path.getFirst())) {
								if (cellIsPathable(nextCell+i)){
									path.addFirst(nextCell+i);
									newPath = false;
									break;
								}
							}
						}
					}
				} else {
					path.addFirst(nextCell);
				}
			}

			//generate a new path
			if (newPath) {
				//If we aren't hunting, always take a full path
				PathFinder.Path full = Dungeon.findPath(this, target, Dungeon.level.passable, fieldOfView, Dungeon.PATHBLOCK_NORMAL);
				if (state != HUNTING && state != INVESTIGATING){
					path = full;
				} else {
					//otherwise, check if other characters are forcing us to take a very slow route
					// and don't try to go around them yet in response, basically assume their blockage is temporary
					PathFinder.Path ignoreChars = Dungeon.findPath(this, target, Dungeon.level.passable, fieldOfView, Dungeon.PATHBLOCK_NOTHING);
					if (ignoreChars != null && (full == null || full.size() > 2*ignoreChars.size())){
						//check if first cell of shorter path is valid. If it is, use new shorter path. Otherwise do nothing and wait.
						path = ignoreChars;
						if (!cellIsPathable(ignoreChars.getFirst())) {
							return false;
						}
					} else {
						path = full;
					}
				}
			}

			if (path != null) {
				step = path.removeFirst();
			} else {
				return false;
			}
		}
		if (step != -1) {
			move( step );
			return true;
		} else {
			return false;
		}
	}
	
	protected boolean getFurther( int target ) {
		if (rooted || target == pos) {
			return false;
		}
		
		int step = Dungeon.flee( this, target, Dungeon.level.passable, fieldOfView, true );
		if (step != -1) {
			move( step );
			return true;
		} else {
			return false;
		}
	}

	CharSprite movementShadow;
	AlphaTweener shadowFade;

	@Override
	public void move(int step, boolean travelling) {
		int from = pos;
		super.move(step, travelling);
		if (usingStealthGamePlay
				&& travelling
				&& sprite != null
				&& !sprite.visible
				&& Dungeon.level.distance(pos, Dungeon.hero.pos) <= 6){
			if (!Dungeon.level.visited[pos] && !Dungeon.level.mapped[pos]){
				//also reveal this cell in the fog of war if it's within a 6 tile path
				PathFinder.buildDistanceMap(Dungeon.hero.pos, Dungeon.level.passable, 6);
				if (PathFinder.distance[pos] != Integer.MAX_VALUE) {
					Dungeon.level.visited[pos] = true;
					GameScene.updateFog(pos, 1);
				}
			}
			//if we don't have a shadow, or it was removed from the scene (e.g. from scene reset)
			if (movementShadow == null || movementShadow.parent == null){
				movementShadow = sprite();
				sprite.parent.add(movementShadow);
			}
			movementShadow.point(DungeonTilemap.raisedTileCenterToWorld(from));
			movementShadow.x -= movementShadow.width()/2f;
			movementShadow.y -= movementShadow.height()/2f;
			movementShadow.move(from, pos);
			movementShadow.alpha(sprite.alpha());
			if (shadowFade == null){
				shadowFade = new AlphaTweener( movementShadow, 0, 1 ) {
					@Override
					protected void updateValues(float progress) {
						if (sprite.visible){
							elapsed = progress = 1;
						}
						progress = (float)Math.pow(progress, 2); //alpha fades slowly then quickly
						super.updateValues(progress);
					}

					@Override
					protected void onComplete() {
						shadowFade = null;
					}
				};
				sprite.parent.add(shadowFade);
			} else {
				shadowFade.elapsed = 0;
			}
		}
	}

	@Override
	public void updateSpriteState() {
		super.updateSpriteState();
		if (Dungeon.hero.buff(TimekeepersHourglass.timeFreeze.class) != null
				|| Dungeon.hero.buff(Swiftthistle.TimeBubble.class) != null)
			sprite.add( CharSprite.State.PARALYSED );
		doWithHordeHead((head) -> sprite.add(CharSprite.State.SHRUNK));
	}
	
	public float attackDelay() {
		float delay = 1f;
		if ( buff(Adrenaline.class) != null) delay /= 1.5f;
		if ( buff(Empowered.class) != null) delay /= 1.35f;
		return delay;
	}
	
	protected boolean doAttack( Char enemy ) {
		
		if (sprite != null && (sprite.visible || enemy.sprite.visible)) {
			sprite.attack( enemy.pos );
			return false;
			
		} else {
			attack( enemy );
			Invisibility.dispel(this);
			spend( attackDelay() );
			return true;
		}
	}
	
	@Override
	public void onAttackComplete() {
		attack( enemy );
		Invisibility.dispel(this);
		spend( attackDelay() );
		super.onAttackComplete();
	}
	
	@Override
	public int defenseSkill( Char enemy ) {
		if (buff(GuidingLight.Illuminated.class) != null){
			//if the attacker is the cleric, they must be using a weapon they have the str for
			if (enemy instanceof Hero){
				Hero h = (Hero) enemy;
				if (!(h.belongings.attackingWeapon() instanceof Weapon)
						|| ((Weapon) h.belongings.attackingWeapon()).STRReq() <= h.STR()){
					return 0;
				}
			} else {
				return 0;
			}
		}

		if ( !surprisedBy(enemy)
				&& paralysed == 0
				&& !(alignment == Alignment.ALLY && enemy == Dungeon.hero)) {
			return this.defenseSkill;
		} else {
			return 0;
		}
	}
	
	@Override
	public int defenseProc( Char enemy, int damage ) {
		
		if (enemy instanceof Hero
				&& ((Hero) enemy).belongings.attackingWeapon() instanceof MissileWeapon){
			Statistics.thrownAttacks++;
			Badges.validateHuntressUnlock();
		}
		
		if (surprisedBy(enemy)) {
			Statistics.sneakAttacks++;
			Badges.validateRogueUnlock();
			//TODO this is somewhat messy, it would be nicer to not have to manually handle delays here
			// playing the strong hit sound might work best as another property of weapon?
			if (Dungeon.hero.belongings.attackingWeapon() instanceof SpiritBow.SpiritArrow
				|| Dungeon.hero.belongings.attackingWeapon() instanceof Dart){
				Sample.INSTANCE.playDelayed(Assets.Sounds.HIT_STRONG, 0.125f);
			} else {
				Sample.INSTANCE.play(Assets.Sounds.HIT_STRONG);
			}
			if (enemy.buff(Preparation.class) != null) {
				Wound.hit(this);
			} else {
				Surprise.hit(this);
			}
		}

		//if attacked by something else than current target, and that thing is closer, switch targets
		//or if attacked by target, simply update target position
		if (state != FLEEING) {
			if (state != HUNTING) {
				alerted = true;
				aggro(enemy);
				target = enemy.pos;
			} else {
				recentlyAttackedBy.add(enemy);
			}
		}

		if (buff(Chungus.class) != null) damage *= 0.6f;

		if (buff(SoulMark.class) != null) {
			int restoration = Math.min(damage, HP+shielding());
			
			//physical damage that doesn't come from the hero is less effective
			if (enemy != Dungeon.hero){
				restoration = Math.round(restoration * 0.4f*Dungeon.hero.pointsInTalent(Talent.SOUL_SIPHON)/3f);
			}
			if (restoration > 0) {
				if (Dungeon.hero.HP < Dungeon.hero.HT && Regeneration.canSustain()) {
					int heal = (int)Math.ceil(restoration * 0.4f);
					Dungeon.hero.HP = Math.min(Dungeon.hero.HT, Dungeon.hero.HP + heal);
					Dungeon.hero.sprite.showStatusWithIcon(CharSprite.POSITIVE, Integer.toString(heal), FloatingText.HEALING);
				}

				Buff.affect(Dungeon.hero, Hunger.class).affectHunger(restoration*Dungeon.hero.pointsInTalent(Talent.SOUL_EATER)/3f);
			}
		}

		return super.defenseProc(enemy, damage);
	}

	@Override
	public float speed() {
		return super.speed() * AscensionChallenge.enemySpeedModifier(this);
	}

	public final boolean surprisedBy( Char enemy ){
		return surprisedBy( enemy, true);
	}

	public boolean surprisedBy( Char enemy, boolean attacking ){
		return enemy == Dungeon.hero
				&& (enemy.invisible > 0 || !enemySeen || (fieldOfView != null && fieldOfView.length == Dungeon.level.length() && !fieldOfView[enemy.pos]))
				&& (!attacking || enemy.canSurpriseAttack());
	}

	//whether the hero should interact with the mob (true) or attack it (false)
	public boolean heroShouldInteract(){
		return alignment != Alignment.ENEMY && buff(Amok.class) == null;
	}

	public boolean isSuppressed(){
		return buff(SkeletonKey.Locked.class) != null || locked;
	}

	@Override
	public boolean isFlying() {
		if (isSuppressed())
			return false;
		return super.isFlying();
	}

	public void aggro(Char ch ) {
		enemy = ch;
		if (state != PASSIVE){
			state = HUNTING;
		}
		showCurrentTarget();
		doWithHordeMinions((minion) -> {
			minion.enemy = ch;
			if (minion.state != minion.PASSIVE){
				minion.state = minion.HUNTING;
			}
			minion.showCurrentTarget();
		});
	}

	public void clearEnemy(){
		enemy = null;
		enemySeen = false;
		if (state == HUNTING) state = WANDERING;
	}
	
	public boolean isTargeting( Char ch){
		return enemy == ch;
	}

	public boolean following(Char follow) {
		if (alignment == follow.alignment) {
			Char targetChar = Actor.findChar(this.target);
			return targetChar == follow;
		}
		return false;

	}

	@Override
	public void damage(int dmg, DamageSource src ) {

		if (!isInvulnerable(src.getClass())) {
			if (state == SLEEPING) {
				state = WANDERING;
			}
			if (!(src.hasProperty(DamageProperty.DECAY))) {
				if (state != HUNTING) {
					alerted = true;
					doWithHordeMinions((minion) -> {
						if (state == HUNTING) {
							minion.state = minion.HUNTING;
						} else if (state == WANDERING) {
							minion.state = minion.WANDERING;
						} else if (state == FLEEING) {
							minion.state = minion.FLEEING;
						}
						minion.alerted = true;
						minion.target = target;
					});
				}
				if (src.hasProperty(DamageProperty.MAGICAL)) {
					recentlyAttackedBy.add(Dungeon.hero);
				}
			}
			if (hordeHead != -1 && Actor.findById(hordeHead) != null){
				Mob hordeHead = (Mob) Actor.findById(this.hordeHead);
				if (hordeHead.isAlive() && !(src instanceof Grim)){
					dmg /= 2;
				}
			}
		}

		if (Dungeon.mode == Dungeon.GameMode.GAUNTLET || Dungeon.mode == Dungeon.GameMode.HARD_GAUNTLET) {
			LockedFloor lock = Dungeon.hero.buff(LockedFloor.class);
			if (lock != null && !isImmune(src.getClass()) && !isInvulnerable(src.getClass())) {
				lock.addTime(dmg*(0.8f - 0.7f*(Dungeon.chapterNumber()/4f)));
			}
		}

		super.damage( dmg, src );
	}
	
	
	@Override
	public void destroy() {
		
		super.destroy();
		
		Dungeon.level.mobs.remove( this );

		if (Dungeon.hero.buff(MindVision.class) != null){
			Dungeon.observe();
			GameScene.updateFog(pos, 2);
		}

		if (Dungeon.hero.isAlive()) {
			
			if (alignment == Alignment.ENEMY) {
				Statistics.enemiesSlain++;
				Badges.validateMonstersSlain();
				Statistics.qualifiedForNoKilling = false;
				if (Dungeon.isChallenged(Conducts.Conduct.CURSE)){
					Dungeon.hero.busy();
					CursedWand.cursedZap(null, enemy != null ? enemy : Dungeon.hero, new Ballistica((enemy != null ? enemy : Dungeon.hero).pos, pos, Ballistica.MAGIC_BOLT), Dungeon.hero::ready);
				}
				Bestiary.setSeen(getClass());
				Bestiary.countEncounter(getClass());

				AscensionChallenge.processEnemyKill(this);
				
				int exp = Dungeon.hero.lvl <= maxLvl || Dungeon.isChallenged(Conducts.Conduct.LEVEL_DOWN) ? EXP : 0;

				//during ascent, under-levelled enemies grant 10 xp each until level 30
				// after this enemy kills which reduce the amulet curse still grant 10 effective xp
				// for the purposes of on-exp effects, see AscensionChallenge.processEnemyKill
				if (Dungeon.hero.buff(AscensionChallenge.class) != null &&
						exp == 0 && maxLvl > 0 && EXP > 0 && Dungeon.hero.lvl < Hero.getMaxLevel()){
					exp = Math.round(10 * spawningWeight());
				}
				if (hordeHead != -1) exp = 0;

				if (exp > 0) {
                    hero.sprite.showStatusWithIcon(
                            Dungeon.isChallenged(Conducts.Conduct.LEVEL_DOWN) ? CharSprite.NEGATIVE : CharSprite.POSITIVE,
                            Integer.toString(exp), FloatingText.EXPERIENCE);
                }
				Dungeon.hero.earnExp(exp, getClass());
				//in the vault level we manually progress ring IDing. 5 enemies defeated to an ID
				if (exp == 0 && Dungeon.level instanceof VaultLevel){
					Item ring = Dungeon.hero.belongings.ring();
					if (ring != null){
						ring.onHeroGainExp(0.2f, Dungeon.hero);
					}
					Item misc = Dungeon.hero.belongings.misc();
					if (misc instanceof Ring){
						misc.onHeroGainExp(0.2f, Dungeon.hero);
					}
				}

				if (Dungeon.hero.subClass == HeroSubClass.MONK){
					Buff.affect(Dungeon.hero, MonkEnergy.class).gainEnergy(this);
				}
			}
		}
	}
	
	@Override
	public void die( Object cause ) {

		if (cause == Chasm.class){
			//50% chance to round up, 50% to round down
			if (EXP % 2 == 1) EXP += Random.Int(2);
			EXP /= 2;
		}

		if (alignment == Alignment.ENEMY){
			if (buff(Trap.HazardAssistTracker.class) != null){
				Statistics.hazardAssistedKills++;
				Badges.validateHazardAssists();
			}

			if (!(cause instanceof Gravery))
				rollToDropLoot();
			else {
				EXP = 0;
				if (!(this instanceof Wraith)) {
					Wraith w = Wraith.spawnForcefullyAt(pos);
					if (w != null) {
						Buff.affect(w, Corruption.class);
						if (Dungeon.level.heroFOV[pos]) {
							CellEmitter.get(pos).burst(ShadowParticle.CURSE, 6);
							Sample.INSTANCE.play(Assets.Sounds.CURSED);
						}
					}
				}
			}

			if (cause == Dungeon.hero || cause instanceof Weapon || cause instanceof Weapon.Enchantment){
				if (Dungeon.hero.hasTalent(Talent.LETHAL_MOMENTUM)
						&& Random.Float() < 0.34f + 0.33f* Dungeon.hero.pointsInTalent(Talent.LETHAL_MOMENTUM)){
					Buff.affect(Dungeon.hero, Talent.LethalMomentumTracker.class, 0f);
				}
				if (!Dungeon.hero.perks.contains(HeroPerk.WEAPON_ABILITIES)
						&& Dungeon.hero.hasTalent(Talent.LETHAL_HASTE)
						&& Dungeon.hero.buff(Talent.LethalHasteCooldown.class) == null){
					Buff.affect(Dungeon.hero, Talent.LethalHasteCooldown.class, 100f);
					Buff.affect(Dungeon.hero, GreaterHaste.class).set(2 + 2*Dungeon.hero.pointsInTalent(Talent.LETHAL_HASTE));
				}
			}

			if (hero.hasTalent(Talent.UNIQUE_ATTENTION)){
				Buff.affect(hero, ArtifactRecharge.class).set(hero.pointsInTalent(Talent.UNIQUE_ATTENTION)*1.5f);
			}

		}

		if (Dungeon.hero.isAlive() && !Dungeon.level.heroFOV[pos] && !(this instanceof EffectTarget)) {
			GLog.i( Messages.get(this, "died") );
		}

		if (cause instanceof ManaSource && Dungeon.hero.perks.contains(HeroPerk.CONJURER_MAGIC)){
			gainMana((ManaSource) cause);
		}

		boolean soulMarked = buff(SoulMark.class) != null;

		doWithHordeMinions((minion) -> {
			minion.state = minion.HUNTING;
			minion.enemy = enemy;
			minion.alerted = true;
			minion.beckon(target);
		});

        if (alignment == Alignment.ENEMY)
            gauntletProcessing();

        super.die( cause );

		if (!(this instanceof Wraith)
				&& soulMarked
				&& Random.Float() < (0.4f*Dungeon.hero.pointsInTalent(Talent.NECROMANCERS_MINIONS)/3f)){
			Wraith w = Wraith.spawnAt(pos, Wraith.class);
			if (w != null) {
				Buff.affect(w, Corruption.class);
				if (Dungeon.level.heroFOV[pos]) {
					CellEmitter.get(pos).burst(ShadowParticle.CURSE, 6);
					Sample.INSTANCE.play(Assets.Sounds.CURSED);
				}
			}
		}
	}

    public void gauntletProcessing() {
        if (Dungeon.mode == Dungeon.GameMode.GAUNTLET || Dungeon.mode == Dungeon.GameMode.HARD_GAUNTLET){
            if (this instanceof Thief){
                if (((Thief) this).item != null) {
                    Dungeon.level.drop( ((Thief) this).item, pos ).sprite.drop();
                    //updates position
                    if (((Thief) this).item instanceof Honeypot.ShatteredPot) ((Honeypot.ShatteredPot)((Thief) this).item).dropPot( this, pos );
                    ((Thief) this).item = null;
                }
            }
            boolean mobsAlive = false;
            for (Mob mob : Dungeon.level.mobs.toArray(new Mob[0])){
                if (mob.isAlive() && mob.alignment == Alignment.ENEMY){
                    mobsAlive = true;
                }
            }
            if (!mobsAlive && Dungeon.level.locked){
                Dungeon.level.drop(new WornKey(Dungeon.depth), Dungeon.hero.pos).sprite.drop();

				if (Dungeon.mode != Dungeon.GameMode.HARD_GAUNTLET) {
					int amountOfGold = 0;
					Random.pushGenerator(Dungeon.seedCurDepth());
					int money = 10;
					for (int i = 0; i < money; i++) {
						amountOfGold += Random.IntRange(30 + Dungeon.scalingDepth() * 10, 60 + Dungeon.scalingDepth() * 20);
					}
					Random.popGenerator();

					Dungeon.level.drop(new Gold().quantity(amountOfGold), Dungeon.hero.pos).sprite.drop();
				}
                Dungeon.level.unseal();
            }
        }
    }

    public void gainMana(ManaSource cause) {
		int gain = (int) Math.floor(Dungeon.hero.ATU()*1.5f* cause.manaModifier(this));
		ManaEmpower emp = Dungeon.hero.buff(ManaEmpower.class);
		if (emp != null){
			gain += emp.manaBoost;
			emp.left--;
			if (emp.left <= 0) {
				emp.detach();
			}
			Sample.INSTANCE.play(Assets.Sounds.CHARGEUP, 0.75f, 1.33f);
		}
		Dungeon.hero.changeMana(gain);
	}

	public float lootChance(){
		float lootChance = this.lootChance;

		float dropBonus = RingOfWealth.dropChanceMultiplier( Dungeon.hero );

		Talent.BountyHunterTracker bhTracker = Dungeon.hero.buff(Talent.BountyHunterTracker.class);
		if (bhTracker != null){
			Preparation prep = Dungeon.hero.buff(Preparation.class);
			if (prep != null){
				// 2/4/8/16% per prep level, multiplied by talent points
				float bhBonus = 0.02f * (float)Math.pow(2, prep.attackLevel()-1);
				bhBonus *= Dungeon.hero.pointsInTalent(Talent.BOUNTY_HUNTER);
				dropBonus += bhBonus;
			}
		}

		dropBonus += ShardOfOblivion.lootChanceMultiplier()-1f;

        if (buff(Tomahawk.Rank3TomahawkTracker.class) != null){
            lootChance *= 0.75f;
        }

		return lootChance * dropBonus;
	}
	
	public void rollToDropLoot(){
		if (Dungeon.isChallenged(Conducts.Conduct.EXPLOSIONS)){
			((Bomb)(new Bomb().random())).explode(pos);
		}

		if (Dungeon.hero.lvl > maxLvl + 2 && !Dungeon.isChallenged(Conducts.Conduct.LEVEL_DOWN)) return;

		MasterThievesArmband.StolenTracker stolen = buff(MasterThievesArmband.StolenTracker.class);
		if (stolen == null || !stolen.itemWasStolen()) {
			if (Random.Float() < lootChance() && Dungeon.mode != Dungeon.GameMode.GAUNTLET && Dungeon.mode != Dungeon.GameMode.HARD_GAUNTLET) {
				Item loot = createLoot();
				if (loot != null) {
					Dungeon.level.drop(Challenges.process(loot), pos).sprite.drop();
				}
			}
		}
		
		//ring of wealth logic
		if (Ring.getBuffedBonus(Dungeon.hero, RingOfWealth.Wealth.class) > 0) {
			int rolls = 1;
			if (properties.contains(Property.BOSS)) rolls = 15;
			else if (properties.contains(Property.MINIBOSS)) rolls = 5;
			ArrayList<Item> bonus = RingOfWealth.tryForBonusDrop(Dungeon.hero, rolls);
			if (bonus != null && !bonus.isEmpty()) {
				for (Item b : bonus) Dungeon.level.drop(b, pos).sprite.drop();
				RingOfWealth.showFlareForBonusDrop(sprite);
			}
		}
		
		//lucky enchant logic
		if (buff(Lucky.LuckProc.class) != null){
			Dungeon.level.drop(buff(Lucky.LuckProc.class).genLoot(), pos).sprite.drop();
			Lucky.showFlare(sprite);
		}

		//soul eater talent
		if (buff(SoulMark.class) != null &&
				Random.Int(10) < Dungeon.hero.pointsInTalent(Talent.SOUL_EATER)){
			Talent.onFoodEaten(Dungeon.hero, 1, null);
		}

		HornOfPlenty.PowerTracker powerTracker;
		if ((powerTracker = hero.buff(HornOfPlenty.PowerTracker.class)) != null){
			powerTracker.reward();
		}

        if (Dungeon.hero.buff(ManaEmpower.class) != null && !Dungeon.hero.perks.contains(HeroPerk.CONJURER_MAGIC)){
            ScrollOfRecharging.charge(Dungeon.hero);
            //artifact recharge
            ArtifactRecharge.chargeArtifacts(hero, 2f);
            //wand recharge
            for (Wand.Charger c : Dungeon.hero.buffs(Wand.Charger.class)) {
                c.gainCharge(0.5f);
            }
            for (Staff.Charger c : Dungeon.hero.buffs(Staff.Charger.class)) {
                c.gainCharge(0.5f);
            }
            ManaEmpower empower = Dungeon.hero.buff(ManaEmpower.class);
            empower.left--;
            if (empower.left <= 0) {
                empower.detach();
            }
        }

	}
	
	protected Object loot = null;
	protected float lootChance = 0;
	
	@SuppressWarnings("unchecked")
	public Item createLoot() {
		Item item;
		if (loot instanceof Generator.Category) {

			item = Generator.randomUsingDefaults( (Generator.Category)loot );

		} else if (loot instanceof Class<?>) {

			if (ExoticPotion.regToExo.containsKey(loot)){
				if (Random.Float() < ExoticCrystals.consumableExoticChance()){
					return Generator.random(ExoticPotion.regToExo.get(loot));
				}
			} else if (ExoticScroll.regToExo.containsKey(loot)){
				if (Random.Float() < ExoticCrystals.consumableExoticChance()){
					return Generator.random(ExoticScroll.regToExo.get(loot));
				}
			}

			item = Generator.random( (Class<? extends Item>)loot );

		} else {

			item = (Item)loot;

		}
		return item;
	}

	//how many mobs this one should count as when determining spawning totals
	public float spawningWeight(){
		if (hasHordeHead())
			return 0;

		return 1;
	}
	
	public boolean reset() {
		return false;
	}
	
	public void beckon( int cell ) {
		
		notice();
		
		if (state != HUNTING && state != FLEEING) {
			state = WANDERING;
		}
		target = cell;
	}
	
	public String description() {
		return Messages.get(this, "desc");
	}

	public String info(){
		String desc = description();

		for (Buff b : buffs(ChampionEnemy.class)){
			desc += "\n\n_" + Messages.titleCase(b.name()) + "_\n" + b.desc();
		}

		if (Dungeon.mode == Dungeon.GameMode.DIFFICULT){
			String harderDesc = Messages.get(this, "harder");
			if (!harderDesc.isEmpty())
				desc += "\n\n" + harderDesc;
		}

		if (hasHordeHead()){
			desc += "\n\n" + Messages.get(Mob.class, "horde");
		}

		return desc;
	}
	
	public void notice() {
		sprite.showAlert();
		showCurrentTarget();
	}

	public void showCurrentTarget(){
		//having absolutely no context is so fickin' awesome, guys
		if (enemy != null && enemy.sprite != null && enemy.sprite.parent != null && sprite != null && sprite.visible && enemy.sprite.visible){
			MagicMissile m = MagicMissile.boltFromChar(sprite.parent,
					MagicMissile.TARGET,
					sprite,
					enemy.pos, null);
			m.setSpeed(350);
			sprite.parent.addToBack(new CharacterizedCell(enemy.sprite, alignment == Alignment.ENEMY ? 0xde625b : 0x00ad0f){
				@Override
				public void update() {
					if ((alpha -= Game.elapsed/3f) > 0) {
						alpha( alpha );
						scale.set( alpha );
						x = owner.x;
						y = owner.y;
					} else {
						killAndErase();
						owner = null;
					}
				}
			});
		}
	}
	
	public void yell( String str ) {
		GLog.newLine();
		GLog.n( "%s: \"%s\" ", Messages.titleCase(name()), str );
	}

	//some mobs have an associated landmark entry, which is added when the hero sees them
	//mobs may also remove this landmark in some cases, such as when a quest is complete or they die
	public Notes.Landmark landmark(){
		return null;
	}

	public static class MagicalAttack implements DamageSource, MirrorOfFates.IndirectAttack {
		public Mob caster;
		public int damage;

		public MagicalAttack(Mob attacker, int damage){
			caster = attacker;
			this.damage = damage;
		}

		@Override
		public EnumSet<DamageProperty> initDmgProperties() {
			return EnumSet.of(DamageProperty.MAGICAL, DamageProperty.REFLECTABLE);
		}

		@Override
		public Char caster() {
			return caster;
		}

		@Override
		public int damage() {
			return damage;
		}
	}

	public interface AiState {
		boolean act( boolean enemyInFOV, boolean justAlerted );
	}

	protected class Sleeping implements AiState {

		public static final String TAG	= "SLEEPING";

		@Override
		public boolean act( boolean enemyInFOV, boolean justAlerted ) {

			//debuffs cause mobs to wake as well
			for (Buff b : buffs()){
				if (b.type == Buff.buffType.NEGATIVE){
					awaken(enemyInFOV);
					if (state == SLEEPING){
						spend(TICK); //wait if we can't wake up for some reason
					}
					return true;
				}
			}

			//can be awoken by the least stealthy hostile present, not necessarily just our target
			if (enemyInFOV || (enemy != null && enemy.invisible > 0)) {

				float highestChance = Float.POSITIVE_INFINITY;
				Char closestHostile = null;

				for (Char ch : Actor.chars()){
					if (fieldOfView[ch.pos] && ch.invisible == 0 && ch.alignment != alignment && ch.alignment != Alignment.NEUTRAL){
						float bestChance = detectionChance(ch);
						//silent steps rogue talent, which also applies to rogue's shadow clone
						if ((ch instanceof Hero || ch instanceof ShadowClone.ShadowAlly || ch instanceof Minion)
								&& Dungeon.hero.hasTalent(Talent.SILENT_STEPS)){
							if (distance(ch) >= 4 - Dungeon.hero.pointsInTalent(Talent.SILENT_STEPS)) {
								bestChance = Float.POSITIVE_INFINITY;
							}
						}
						//flying characters are naturally stealthy
						if (ch.isFlying() && distance(ch) >= 2){
							bestChance = Float.POSITIVE_INFINITY;
						}
						if (bestChance < highestChance){
							highestChance = bestChance;
							closestHostile = ch;
						}
					}
				}

				if (closestHostile != null && Random.Float() < detectionChance(closestHostile)) {
					awaken(enemyInFOV);
					if (state == SLEEPING){
						spend(TICK); //wait if we can't wake up for some reason
					}
					return true;
				}

			}

			enemySeen = false;
			spend( TICK );

			return true;
		}

		//chance is 1 in (distance + stealth)
		protected float detectionChance( Char enemy ){
			return 1 / (distance( enemy ) + enemy.stealth());
		}

		protected void awaken( boolean enemyInFOV ){
			if (enemyInFOV) {
				enemySeen = true;
				notice();
				state = HUNTING;
				target = enemy.pos;
			} else {
				notice();
				state = WANDERING;
				target = Dungeon.level.randomDestination( Mob.this );
			}
			doWithHordeMinions((minion) -> minion.beckon(target));

			spend(TIME_TO_WAKE_UP);
		}
	}

	protected class Wandering implements AiState {

		public static final String TAG	= "WANDERING";

		@Override
		public boolean act( boolean enemyInFOV, boolean justAlerted ) {
			if (enemyInFOV && (justAlerted || Random.Float() < detectionChance(enemy))) {

				return noticeEnemy();

			} else {

				return continueWandering();

			}
		}

		//chance is 1 in (distance/2 + stealth)
		protected float detectionChance( Char enemy ){
			return 1 / (distance( enemy ) / 2f + enemy.stealth());
		}

		protected boolean noticeEnemy(){
			enemySeen = true;
			
			notice();
			alerted = true;
			state = HUNTING;
			target = enemy.pos;

			doWithHordeMinions((minion) -> minion.beckon(target));
			
			return true;
		}
		
		protected boolean continueWandering(){
			enemySeen = false;
			
			int oldPos = pos;
			if (target != -1 && getCloser( target )) {
				spend( 1 / speed() );
				return moveSprite( oldPos, pos );
			} else {
				target = randomDestination();
				doWithHordeMinions((minion) -> minion.beckon(target));
				spend( TICK );
			}
			
			return true;
		}

		protected int randomDestination(){
			if (hasHordeHead())
				return ((Mob)Actor.findById(hordeHead)).pos;
			return Dungeon.level.randomDestination( Mob.this );
		}
		
	}

	//we keep a list of characters we were recently hit by, so we can switch targets if needed
	protected ArrayList<Char> recentlyAttackedBy = new ArrayList<>();

	protected class Hunting implements AiState {

		public static final String TAG	= "HUNTING";

		@Override
		public boolean act( boolean enemyInFOV, boolean justAlerted ) {
			enemySeen = enemyInFOV;
			if (enemyInFOV && !isCharmedBy( enemy ) && canAttack( enemy ) && !canBeIgnored( enemy )) {

				recentlyAttackedBy.clear();
				target = enemy.pos;
				return doAttack( enemy );

			} else {

				//if we cannot attack our target, but were hit by something else that
				// is visible and attackable or closer, swap targets
				if (handleRecentAttackers()){
                    showCurrentTarget();
					return act( true, justAlerted );
				}

				if (enemyInFOV) {
					target = enemy.pos;
				} else if (enemy == null) {
					sprite.showLost();
					if (Dungeon.isChallenged(Conducts.Conduct.SLEEPY) && alignment != Alignment.ALLY){
						state = SLEEPING;
					}
					else state = WANDERING;
					target = ((Mob.Wandering)WANDERING).randomDestination();
					spend( TICK );
					return true;
				}
				
				int oldPos = pos;
				if (target != -1 && getCloser( target )) {
					
					spend( 1 / speed() );
					return moveSprite( oldPos,  pos );

				} else {

					return handleUnreachableTarget(enemyInFOV, justAlerted);
				}
			}
		}

		protected boolean handleRecentAttackers(){
			boolean swapped = false;
			if (!recentlyAttackedBy.isEmpty()){
				for (Char ch : recentlyAttackedBy){
					if (ch != null && ch.isActive() && Actor.chars().contains(ch) && alignment != ch.alignment && fieldOfView[ch.pos] && ch.invisible == 0 && !isCharmedBy(ch)) {
						if (canAttack(ch) || enemy == null || modifyPriority(ch, ch.targetPriority()*Dungeon.level.distance(pos, ch.pos)) < modifyPriority(enemy, enemy.targetPriority()*Dungeon.level.distance(pos, enemy.pos))) {
							enemy = ch;
							target = ch.pos;
							swapped = true;
						}
					}
				}
				recentlyAttackedBy.clear();
			}
			return swapped;
		}

		//prevents rare infinite loop cases
		protected boolean recursing = false;

		//Try to switch targets to another enemy that is closer or reachable
		//unless we have already done that and still can't move toward them, then move on.
		protected boolean handleUnreachableTarget(boolean enemyInFOV, boolean justAlerted){

			//if we are large, and being attacked by an unreachable enemy out of FOV
			// then try to 'side-step' a bit vs. a path to them, to try and put them into view
			if (enemy != null && hasProp(Mob.this, Property.LARGE) && !enemyInFOV && justAlerted) {

				PathFinder.buildDistanceMap(enemy.pos, Dungeon.level.passable, 8);
				for (int i : PathFinder.NEIGHBOURS8) {
					if (Dungeon.level.openSpace[pos + i] && PathFinder.distance[pos + i] <= PathFinder.distance[pos]) {
						target = pos + i;
						return true;
					}
				}
			};

			if (!recursing) {
				Char oldEnemy = enemy;
				enemy = null;
				enemy = chooseEnemy();
				if (enemy != null && enemy != oldEnemy) {
					recursing = true;
					showCurrentTarget();
                    boolean result = act(enemyInFOV, justAlerted);
                    recursing = false;
                    return result;
                }
            }

			spend( TICK );
			if (!enemyInFOV) {
				sprite.showLost();
				state = WANDERING;
				target = ((Mob.Wandering)WANDERING).randomDestination();
			}
			return true;
		}
	}

	//essentially a more aggressive version of wandering, where target pos is updated like hunting.
	//not currently used directly by mobs outside of the vault, which also add more behaviour here
	protected class Investigating extends Wandering {

		public static final String TAG	= "INVESTIGATING";

		@Override
		public boolean act(boolean enemyInFOV, boolean justAlerted) {
			if (enemyInFOV){
				target = enemy.pos;
			} else {
				//we lose our target BEFORE reaching their last known position
				if (Dungeon.level.distance(pos, target) <= 1){
					sprite.showLost();
					state = WANDERING;
					target = ((Mob.Wandering)WANDERING).randomDestination();
					spend( TICK );
					return true;
				}
			}
			return super.act(enemyInFOV, justAlerted);
		}

		//same detection chance as wandering

	}

	protected class Fleeing implements AiState {

		public static final String TAG	= "FLEEING";

		@Override
		public boolean act( boolean enemyInFOV, boolean justAlerted ) {
			enemySeen = enemyInFOV;
			//triggers escape logic when 0-dist rolls a 6 or greater.
			if (enemy == null || !enemyInFOV && 1 + Random.Int(Dungeon.level.distance(pos, target)) >= 6){
				escaped();
				if (state != FLEEING){
					spend( TICK );
					return true;
				}
			
			//if enemy isn't in FOV, keep running from their previous position.
			} else if (enemyInFOV) {
				target = enemy.pos;
			}

			int oldPos = pos;
			if (target != -1 && getFurther( target )) {

				spend( 1 / speed() );
				return moveSprite( oldPos, pos );

			} else {

				spend( TICK );
				nowhereToRun();

				return true;
			}
		}

		protected void escaped(){
			//does nothing by default, some enemies have special logic for this
		}

		//enemies will turn and fight if they have nowhere to run and aren't affect by terror
		protected void nowhereToRun() {
			if (buff( Terror.class ) == null && buff( Dread.class ) == null) {
				if (enemySeen) {
					sprite.showStatus(CharSprite.WARNING, Messages.get(Mob.class, "rage"));
					state = HUNTING;
				} else {
					state = WANDERING;
				}
			}
		}
	}

	protected class Passive implements AiState {

		public static final String TAG	= "PASSIVE";

		@Override
		public boolean act( boolean enemyInFOV, boolean justAlerted ) {
			enemySeen = enemyInFOV;
			spend( TICK );
			return true;
		}
	}


	// *** Alternative investigating, wandering, and sleeping behaviour for stealth gameplay ***
	// Currently exclusively used in the dwarven vault

	//swaps AI logic for stealth gameplay.
	// This is persisted over save/load, mobs with custom AI logic may need to override this
	public void activateSteathGameplayBehaviour(){
		if (!usingStealthGamePlay) {
			usingStealthGamePlay = true;
			AiState oldInvestigate = INVESTIGATING;
			INVESTIGATING = new StealthGameplayInvestigating();
			if (state == oldInvestigate) {
				state = INVESTIGATING;
			}

			AiState oldWander = WANDERING;
			WANDERING = new StealthGameplayWandering();
			if (state == oldWander) {
				state = WANDERING;
			}

			AiState oldSleep = SLEEPING;
			SLEEPING = new StealthGameplaySleeping();
			if (state == oldSleep){
				state = SLEEPING;
			}
		}
	}

	private boolean usingStealthGamePlay;

	//detection chance is lower on the first turn of investigating
	private int investigatingTurns;

	protected class StealthGameplayInvestigating extends Investigating {

		@Override
		public boolean act(boolean enemyInFOV, boolean justAlerted) {
			if (enemyInFOV){
				investigatingTurns++;
			} else {
				investigatingTurns = 0;
			}
			return super.act(enemyInFOV, justAlerted);
		}

		@Override
		//chance is 1 in (distance/2 + stealth) at base (classic wandering), but reduced if enemy was only just seen
		protected float detectionChance( Char enemy ){
			float chance = 1 / (distance( enemy ) / 2f + enemy.stealth());
			if (investigatingTurns == 1 && chance <= 1){
				chance -= 0.33f;
			}
			return chance;
		}
	}

	public void setupStealthGameplayWanderPositions(int[] wanderPositions, int startingIdx){
		this.wanderPositions = wanderPositions;
		wanderPosIdx = startingIdx;
	}

	//in stealth gameplay mobs wander to more consistent pre-determined locations
	private int wanderPosIdx = 0;
	private int[] wanderPositions;

	protected class StealthGameplayWandering extends Wandering {

		@Override
		public boolean act(boolean enemyInFOV, boolean justAlerted) {
			return super.act(enemyInFOV, justAlerted);
		}

		@Override
		protected float detectionChance( Char enemy ){
			//defaults to 1 in (distance + stealth) (classic sleeping detection)
			if (!Dungeon.level.adjacent(pos, previousPos)){
				return 1 / (distance( enemy ) + enemy.stealth());
			}

			float movementDir = PointF.angle(Dungeon.level.cellToPoint(previousPos), Dungeon.level.cellToPoint(pos))/PointF.G2R;;
			float enemyDir = PointF.angle(Dungeon.level.cellToPoint(pos), Dungeon.level.cellToPoint(enemy.pos))/PointF.G2R;
			//classic wandering detection if enemy is touching a 75 degree cone of vision and within 6 tiles
			if (Math.abs(enemyDir - movementDir) <= 37.5f && Dungeon.level.distance(pos, enemy.pos) <= 6){
				return 1 / (distance( enemy ) / 2f + enemy.stealth());
			//classic sleeping (i.e. default) detection if enemy is touching a 150 degree vision cone
			} else if (Math.abs(enemyDir - movementDir) <= 75f){
				return 1 / (distance( enemy ) + enemy.stealth());
			//otherwise uses very low chance detection (1/8 at 2 tiles, 0% at 3+)
			} else {
				float chance = 1 / (float)Math.pow((distance( enemy ) + enemy.stealth()), 3);
				if (chance < 0.1f){
					return 0;
				} else {
					return chance;
				}
			}
		}

		@Override
		protected boolean noticeEnemy() {
			super.noticeEnemy();
			alerted = false;
			state = INVESTIGATING;
			investigatingTurns = 0;
			sprite.showInvestigate();
			spend(TICK);
			//hero must know if they are detected
			if (!Dungeon.level.heroFOV[pos]){
				Buff.affect(Dungeon.hero, TalismanOfForesight.CharAwareness.class, 1f).charID = id();
			}
			return true;
		}

		@Override
		protected int randomDestination() {
			//stay still by default if given no other wandering behaviour
			if (wanderPositions == null){
				wanderPositions = new int[1];
				wanderPositions[0] = pos;
			}

			int wanderPos = wanderPositions[wanderPosIdx];
			if (wanderPos == pos) {
				if (wanderPositions.length > 1) {
					wanderPosIdx++;
					if (wanderPosIdx == wanderPositions.length) {
						wanderPosIdx = 0;
					}
					wanderPos = wanderPositions[wanderPosIdx];
				} else {
					//reset this, representing the mob looking around in place
					previousPos = pos;
					sprite.idle();
				}
			}
			return wanderPos;
		}
	}

	protected class StealthGameplaySleeping extends Sleeping {

		@Override
		public boolean act(boolean enemyInFOV, boolean justAlerted) {
			//stay still by default if given no other wandering behaviour
			if (wanderPositions == null){
				wanderPositions = new int[1];
				wanderPositions[0] = pos;
			}
			return super.act(enemyInFOV, justAlerted);
		}

		protected void awaken(boolean enemyInFOV) {
			super.awaken(enemyInFOV);
			if (state == HUNTING){
				alerted = false;
				state = INVESTIGATING;
				investigatingTurns = 0;
				sprite.showInvestigate();
				//hero must know if they are detected
				if (!Dungeon.level.heroFOV[pos]){
					Buff.affect(Dungeon.hero, TalismanOfForesight.CharAwareness.class, 1f).charID = id();
				}
			}
		}

		//chance is 1 in (distance + stealth)^2
		//set to 0 if below 10% (usually happens at 4+ distance)
		@Override
		protected float detectionChance( Char enemy ){
			float chance = 1 / (float)Math.pow((distance( enemy ) + enemy.stealth()), 2);
			if (chance < 0.1f){
				return 0;
			} else {
				return chance;
			}
		}
	}
	
	private static ArrayList<Mob> heldAllies = new ArrayList<>();

	public static void holdAllies( Level level ){
		holdAllies(level, Dungeon.hero.pos);
	}

	public static void holdAllies( Level level, int holdFromPos ){
		heldAllies.clear();
		for (Mob mob : level.mobs.toArray( new Mob[0] )) {
			//preserve directable allies or empowered intelligent allies no matter where they are
			if (mob instanceof DirectableAlly
				|| (mob.intelligentAlly && PowerOfMany.getPoweredAlly() == mob)) {
				if (mob instanceof DirectableAlly) {
					((DirectableAlly) mob).clearDefensingPos();
				}
				level.mobs.remove( mob );
				heldAllies.add(mob);
				
			//preserve minions no matter where they are
			} if (mob instanceof Minion || mob instanceof GoatClone) {
				level.mobs.remove( mob );
				heldAllies.add(mob);

			//preserve other intelligent allies if they are near the hero
			} else if (mob.alignment == Alignment.ALLY
					&& mob.intelligentAlly
					&& Dungeon.level.distance(holdFromPos, mob.pos) <= 5){
				level.mobs.remove( mob );
				heldAllies.add(mob);
			}
		}
	}

	public static void restoreAllies( Level level, int pos ){
		restoreAllies(level, pos, -1);
	}

	public static void restoreAllies( Level level, int pos, int gravitatePos ){
		if (!heldAllies.isEmpty()){
			
			ArrayList<Integer> candidatePositions = new ArrayList<>();
			for (int i : PathFinder.NEIGHBOURS8) {
				if (!Dungeon.level.solid[i+pos] && !Dungeon.level.avoid[i+pos] && level.findMob(i+pos) == null){
					candidatePositions.add(i+pos);
				}
			}

			//gravitate pos sets a preferred location for allies to be closer to
			if (gravitatePos == -1) {
				Collections.shuffle(candidatePositions);
			} else {
				Collections.sort(candidatePositions, new Comparator<Integer>() {
					@Override
					public int compare(Integer t1, Integer t2) {
						return Dungeon.level.distance(gravitatePos, t1) -
								Dungeon.level.distance(gravitatePos, t2);
					}
				});
			}

			//can only have one empowered ally at once, prioritize incoming ally
			if (Stasis.getStasisAlly() != null){
				for (Mob mob : level.mobs.toArray( new Mob[0] )) {
					if (mob.buff(PowerOfMany.PowerBuff.class) != null){
						mob.buff(PowerOfMany.PowerBuff.class).detach();
					}
				}
			}

			for (Mob ally : heldAllies) {

				//can only have one empowered ally at once, prioritize incoming ally
				if (ally.buff(PowerOfMany.PowerBuff.class) != null){
					for (Mob mob : level.mobs.toArray( new Mob[0] )) {
						if (mob.buff(PowerOfMany.PowerBuff.class) != null){
							mob.buff(PowerOfMany.PowerBuff.class).detach();
						}
					}
				}

				level.mobs.add(ally);
				ally.state = ally.WANDERING;
				
				if (!candidatePositions.isEmpty()){
					ally.pos = candidatePositions.remove(0);
				} else {
					ally.pos = pos;
				}
				if (ally.sprite != null) ally.sprite.place(ally.pos);

				if (ally.fieldOfView == null || ally.fieldOfView.length != level.length()){
					ally.fieldOfView = new boolean[level.length()];
				}
				Dungeon.level.updateFieldOfView( ally, ally.fieldOfView );
				
			}
		}
		heldAllies.clear();
	}
	
	public static void clearHeldAllies(){
		heldAllies.clear();
	}
}

