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

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Degrade;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroPerk;
import com.shatteredpixel.shatteredpixeldungeon.items.TypedItem;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.abilities.MeleeAbility;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.watabou.utils.Bundle;
import com.watabou.utils.GameMath;

public abstract class TypedMeleeWeapon extends MeleeWeapon implements TypedItem {

    int type = 1;

    @Override
    public int type() {
        return type;
    }

    @Override
    public void type(int type) {
        this.type = type;
    }

    public float powerLevel(){
        return powerLevel(type());
    }

    public float powerLevel(int type){
        float power = ((Dungeon.hero == null ? 0 : Dungeon.hero.STR()) - STRTypedReq(type)) / 1.5f;
        if (Dungeon.hero != null){
            if (Dungeon.hero.buff(Degrade.class) != null)
                power -= 1.5f;
        }
        return Math.max(0, power);
    }

    @Override
    public int level() {
        int level = (int) powerLevel();
        if (curseInfusionBonus) level += 1 + level/6;
        return level;
    }

    @Override
    public int visiblyUpgraded() {
        return 0;
    }

    @Override
    public int buffedVisiblyUpgraded() {
        return 0;
    }

    @Override
    public boolean isUpgradable() {
        return false;
    }

    @Override
    public boolean canBeCurseInfused() {
        return true;
    }

    @Override
    public int STRReq(int lvl){
        return STRTypedReq(type());
    }

    public int STRTypedReq(int type) {
        switch (type){
            case 1: return (8 + tier * 2);
            case 2: return (8 + tier * 2);
            case 3: return (8 + tier * 2);
        }
        return 0;
    }

    @Override
    public int min() {
        return Math.max(0, Math.round(min(powerLevel() )));
    }

    @Override
    public int min(int lvl) {
        return Math.round(min(powerLevel()));
    }

    public float min(float lvl) {
        return min(lvl, type());
    }

    public float min(float lvl, int type) {
        switch (type){
            case 1: return tier + lvl;
            case 2: return tier + lvl;
            case 3: return tier + lvl;
        }
        return 0;
    }

    @Override
    public int max() {
        return Math.max(0, Math.round(max(powerLevel() )));
    }

    @Override
    public int max(int lvl) {
        return Math.round(max(powerLevel()));
    }

    public float max(float lvl) {
        return max(lvl, type());
    }

    public float max(float lvl, int type) {
        switch (type){
            case 1: return 5*(tier+1) + lvl*(tier+1);
            case 2: return 5*(tier+1) + lvl*(tier+1);
            case 3: return 5*(tier+1) + lvl*(tier+1);
        }
        return 0;
    }

    public float delayMod(int rank){
        switch (rank){
            case 1: return 1.0f;
            case 2: return 1.0f;
            case 3: return 1.0f;
        }
        return 1f;
    }

    @Override
    protected float baseDelay(Char owner) {
        return super.baseDelay(owner)*delayMod(type());
    }

    public float accuracyMod(int rank){
        switch (rank){
            case 1: return 1.0f;
            case 2: return 1.0f;
            case 3: return 1.0f;
        }
        return 1f;
    }

    @Override
    public float accuracyFactor(Char owner, Char target) {
        return super.accuracyFactor(owner, target)*accuracyMod(type());
    }

    @Override
    public void duelistAbility(Hero hero, Integer target) {
        ability().proc(hero, target);
    }

    public MeleeAbility ability(){
        return ability(type());
    }

    public abstract MeleeAbility ability(int type);

    @Override
    public String targetingPrompt() {
        if (ability().needsTargeting())
            return Messages.get(this, "prompt");
        return null;
    }

    @Override
    public String actionName(String action, Hero hero) {
        if (action.equals(AC_ABILITY)){
            return Messages.upperCase(Messages.get(ability(), "name"));
        } else {
            return super.actionName(action, hero);
        }
    }

    @Override
    public String abilityInfo() {
        return abilityInfo(type(), powerLevel());
    }

    public String abilityInfo(int type, float power) {
        return ability(type).description(power);
    }

    @Override
    protected int baseChargeUse(Hero hero, Char target) {
        return ability().baseChargeUse(hero, target);
    }

    @Override
    public String getTypeMessage(int type){
        String rankMessage = generalRankMessage(type);
        if (!Messages.get(this, "type" + type).startsWith("!!"))
            rankMessage += "\n\n" + Messages.get(this, "type" + type);
        if (Dungeon.hero != null && Dungeon.hero.perks.contains(HeroPerk.WEAPON_ABILITIES)) {
            MeleeAbility ability = ability(type);
            rankMessage += "\n\n" + Messages.get(this, "duelist_generic", Messages.titleCase(ability(type).name()), ability.genericInfo(powerLevel(type), type));
        }
        return rankMessage;
    }

    protected String generalRankMessage(int type) {
        return Messages.get(this, "type_info",
                STRTypedReq(type),
                GameMath.printAverage(
                        Math.round(augment.damageFactor(min(powerLevel(type), type))),
                        Math.round(augment.damageFactor(max(powerLevel(type), type)))),
                Messages.decimalFormat("#.##", 1.0f/delayMod(type)),
                Messages.decimalFormat("#.##", accuracyMod(type)*100)
        );
    }

    @Override
    public String statsInfo() {
        String statsInfo = Messages.get(this, "stats_desc" + type);
        if (statsInfo.equals("") || statsInfo.startsWith("!!")) {
            statsInfo = Messages.get(this, "stats_desc");
        }
        statsInfo += reinforceCooldownDescription();
        return statsInfo;
    }

    private static final String TYPE = "rank";

    @Override
    public void storeInBundle(Bundle bundle) {
        super.storeInBundle(bundle);
        bundle.put(TYPE, type);
    }

    @Override
    public void restoreFromBundle(Bundle bundle) {
        super.restoreFromBundle(bundle);
        if (bundle.contains(TYPE))
            type = bundle.getInt(TYPE);
        else
            type = 1;
    }
}
