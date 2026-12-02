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

package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.GauntletKing;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.RatKingSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.ItemButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;

import java.util.ArrayList;

public class WndGauntletRewards extends Window {
    private static final int WIDTH		= 120;
    private static final int BTN_SIZE	= 24;
    private static final int BTN_GAP	= 4;
    private static final int GAP		= 2;

    private ArrayList<RewardButton> buttons = new ArrayList<>();

    public WndGauntletRewards(){
        super();

        IconTitle titlebar = new IconTitle();
        titlebar.icon( new RatKingSprite());
        titlebar.label( Messages.get(GauntletKing.class, "name") );
        RenderedTextBlock message = PixelScene.renderTextBlock(Messages.get(this, "description"), 6);

        titlebar.setRect( 0, 0, WIDTH, 0 );
        add( titlebar );

        message.maxWidth(WIDTH);
        message.setPos(0, titlebar.bottom() + GAP);
        add( message );

        float pos = message.top() + message.height();

        for (int i = 0; i < GauntletKing.Tracker.consumables.size(); i++){
            RewardButton btnItem = createItemButton(i, true, GauntletKing.Tracker.blockedConsumable);
            btnItem.item( GauntletKing.Tracker.consumables.get(i) );
            btnItem.setRect(
                    (WIDTH - BTN_GAP) / GauntletKing.Tracker.consumables.size() + (BTN_SIZE+BTN_GAP)*(i-1),
                    pos + BTN_GAP, BTN_SIZE, BTN_SIZE );
            add( btnItem );
            buttons.add(btnItem);
        }

        pos += BTN_SIZE;

        for (int i = 0; i < GauntletKing.Tracker.equippables.size(); i++){
            RewardButton btnItem = createItemButton(i, false, GauntletKing.Tracker.blockedEquippable);
            btnItem.item( GauntletKing.Tracker.equippables.get(i) );
            btnItem.setRect(
                    (WIDTH - BTN_GAP) / GauntletKing.Tracker.equippables.size() + (BTN_SIZE+BTN_GAP)*(i-1),
                    pos + BTN_GAP, BTN_SIZE, BTN_SIZE );
            add( btnItem );
            buttons.add(btnItem);
        }

        resize(WIDTH, (int) pos + BTN_SIZE + BTN_GAP);
    }

    private RewardButton createItemButton(int i, boolean consumable, final int typeToBlock) {
        return new RewardButton(typeToBlock, i, consumable);
    }

    public void selectReward(int index, boolean consumable){
        Item item;

        if (consumable){
            item = GauntletKing.Tracker.consumables.get(index);
            if (GauntletKing.Tracker.blockedConsumable == -1){
                GauntletKing.Tracker.blockedConsumable = index;
            } else {
                GauntletKing.Tracker.blockedConsumable = -2;
            }
        } else {
            item = GauntletKing.Tracker.equippables.get(index);
            if (GauntletKing.Tracker.blockedEquippable == -1){
                GauntletKing.Tracker.blockedEquippable = index;
            } else {
                GauntletKing.Tracker.blockedEquippable = -2;
            }
        }

        item = Challenges.process(item);

        if (item.doPickUp( Dungeon.hero )) {
            GLog.i( Messages.capitalize(Messages.get(Dungeon.hero, "you_now_have", item.name())) );
        } else {
            Dungeon.level.drop( item, Dungeon.hero.pos ).sprite.drop();
        }

        for (RewardButton button : buttons) {
            button.relay(button.consumable ? GauntletKing.Tracker.blockedConsumable : GauntletKing.Tracker.blockedEquippable);
        }
        if (GauntletKing.Tracker.blockedEquippable == -2 && GauntletKing.Tracker.blockedConsumable == -2)
            hide();
    }

    private class RewardButton extends ItemButton {
        private int typeToBlock;
        private final int i;
        private final boolean consumable;

        public RewardButton(int typeToBlock, int i, boolean consumable) {
            this.typeToBlock = typeToBlock;
            this.i = i;
            this.consumable = consumable;
        }

        @Override
        protected void layout() {
            super.layout();

            slot.enable(typeToBlock != i && typeToBlock != -2);
        }

        public void relay(int typeToBlock){
            this.typeToBlock = typeToBlock;
            slot.enable(this.typeToBlock != i && this.typeToBlock != -2);
        }

        @Override
        protected void onClick() {
            if (typeToBlock != i && typeToBlock != -2) {
                GameScene.show(new WndReward(item(), () -> {
                    selectReward(i, consumable);
                }));
            }
        }
    }
}
