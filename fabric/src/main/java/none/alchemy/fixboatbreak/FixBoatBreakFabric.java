package none.alchemy.fixboatbreak;

import net.fabricmc.api.ModInitializer;

public class FixBoatBreakFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        FixBoatBreakCommon.init();
    }
}
