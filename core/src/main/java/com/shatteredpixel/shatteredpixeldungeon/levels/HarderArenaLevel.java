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

package com.shatteredpixel.shatteredpixeldungeon.levels;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.GauntletKing;
import com.shatteredpixel.shatteredpixeldungeon.levels.builders.Builder;
import com.shatteredpixel.shatteredpixeldungeon.levels.builders.LineBuilder;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.sewerboss.SewerBossExitRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.LaboratoryRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.StandardRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.entrance.EntranceRoom;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;

import java.util.ArrayList;

public class HarderArenaLevel extends ArenaLevel {

    @Override
    protected Builder builder() {
        return new LineBuilder()
                .setPathVariance(0f)
                .setPathLength(1f, new float[]{1})
                .setTunnelLength(new float[]{2, 1, 0}, new float[]{1});
    }

    @Override
    protected void createMobs() {
        GauntletKing.Tracker.spawnKing(this, roomEntrance);
        super.createMobs();
    }

    @Override
    public void unseal() {
        super.unseal();

        set( entrance(), Terrain.WALL );
        GameScene.updateMap( entrance() );
    }

    @Override
    protected ArrayList<Room> initRooms() {
        ArrayList<Room> initRooms = new ArrayList<>();
        initRooms.add ( roomEntrance = new EntranceRoom());
        initRooms.add( roomExit = new SewerBossExitRoom());

        for (int i = 0; i < 2 + Dungeon.depth / Dungeon.chapterSize(); i++) {
            StandardRoom s = StandardRoom.createRoom();
            initRooms.add(s);
        }
        if (Dungeon.depth % 3 == 0){
            initRooms.add(new LaboratoryRoom());
        }

        return initRooms;
    }
}
