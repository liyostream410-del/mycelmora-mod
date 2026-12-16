
package com.mycelmora.core.event;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import com.mycelmora.MYCELMORA;

import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

public class FirstContactData extends SavedData {

    private long targetGameTime = -1L;

    private FirstContactStage stage = FirstContactStage.WAITING;

    private static final Codec<FirstContactStage> STAGE_CODEC =
            Codec.STRING.xmap(
                    FirstContactStage::valueOf,
                    FirstContactStage::name
            );

    private static final Codec<FirstContactData> CODEC =
            RecordCodecBuilder.create(instance ->
                    instance.group(
                            Codec.LONG.fieldOf("target_game_time")
                                    .forGetter(FirstContactData::getTargetGameTime),

                            STAGE_CODEC.fieldOf("stage")
                                    .forGetter(FirstContactData::getStage)
                    ).apply(instance, FirstContactData::new)
            );

    private static final SavedDataType<FirstContactData> TYPE =
            new SavedDataType<>(
                    MYCELMORA.id("first_contact"),
                    FirstContactData::new,
                    CODEC,
                    null
            );

    public FirstContactData() {
    }

    public FirstContactData(long targetGameTime, FirstContactStage stage) {
        this.targetGameTime = targetGameTime;
        this.stage = stage;
    }

    public long getTargetGameTime() {
        return targetGameTime;
    }

    public FirstContactStage getStage() {
        return stage;
    }

    public void schedule(long targetGameTime) {
        if (this.targetGameTime < 0) {
            this.targetGameTime = targetGameTime;
            setDirty();
        }
    }

    public void setStage(FirstContactStage stage) {
        if (this.stage != stage) {
            this.stage = stage;
            setDirty();
        }
    }

    public static FirstContactData get(MinecraftServer server) {
        return server.getDataStorage().computeIfAbsent(TYPE);
    }
}
