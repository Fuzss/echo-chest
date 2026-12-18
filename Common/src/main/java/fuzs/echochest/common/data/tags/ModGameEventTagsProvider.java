package fuzs.echochest.common.data.tags;

import fuzs.echochest.common.init.ModRegistry;
import fuzs.echochest.common.init.ModTags;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.gameevent.GameEvent;

public class ModGameEventTagsProvider extends AbstractTagsProvider<GameEvent> {

    public ModGameEventTagsProvider(DataProviderContext context) {
        super(Registries.GAME_EVENT, context);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(ModTags.GameEvents.ECHO_CHEST_CAN_LISTEN_GAME_EVENT_TAG)
                .add(GameEvent.ENTITY_DIE, GameEvent.HIT_GROUND, ModRegistry.ITEM_TICK_GAME_EVENT);
    }
}
