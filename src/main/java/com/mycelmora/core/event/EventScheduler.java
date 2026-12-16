package com.mycelmora.core.event;

import java.util.concurrent.ThreadLocalRandom;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

import com.mycelmora.MYCELMORA;

public final class EventScheduler {

    private static final long TICKS_PER_DAY = 24000L;

    private static final int MIN_DELAY_DAYS = 7;
    private static final int MAX_DELAY_DAYS = 10;

    private static final int DAY_RANGE =
            MAX_DELAY_DAYS - MIN_DELAY_DAYS + 1;

    private EventScheduler() {
    }

    static int dayFromRandomOffset(int offset) {
        if (offset < 0 || offset >= DAY_RANGE) {
            throw new IllegalArgumentException("Invalid random offset");
        }

        return MIN_DELAY_DAYS + offset;
    }

    public static void tick(ServerLevel level) {

        if (level.dimension() != Level.OVERWORLD) {
            return;
        }

        FirstContactData data =
                FirstContactData.get(level.getServer());

        if (data.getTargetGameTime() < 0) {

            int randomOffset =
                    ThreadLocalRandom.current().nextInt(DAY_RANGE);

            int delayDays = dayFromRandomOffset(randomOffset);

            long targetTime = level.getGameTime()
                    + (delayDays * TICKS_PER_DAY);

            data.schedule(targetTime);

            MYCELMORA.LOGGER.info(
                    "First Contact scheduled in {} Minecraft days.",
                    delayDays
            );

            return;
        }

        if (data.getStage() == FirstContactStage.WAITING
                && level.getGameTime() >= data.getTargetGameTime()) {

            data.setStage(FirstContactStage.ATMOSPHERIC_WARNING);

            MYCELMORA.LOGGER.info(
                    "MYCELMORA First Contact: Atmospheric Warning started."
            );
        }
    }
}
