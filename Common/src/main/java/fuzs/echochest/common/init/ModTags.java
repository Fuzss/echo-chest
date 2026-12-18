package fuzs.echochest.common.init;

import fuzs.echochest.common.EchoChest;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.gameevent.GameEvent;

public class ModTags {
    public static class GameEvents {
        public static final TagKey<GameEvent> ECHO_CHEST_CAN_LISTEN_GAME_EVENT_TAG = register("echo_chest_can_listen");

        private static TagKey<GameEvent> register(String name) {
            return TagKey.create(Registries.GAME_EVENT, EchoChest.id(name));
        }
    }
}
