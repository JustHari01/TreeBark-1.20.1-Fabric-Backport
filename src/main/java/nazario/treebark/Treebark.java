package nazario.treebark;

import net.fabricmc.api.ModInitializer;

public class Treebark implements ModInitializer {

    public static final String MOD_ID = "treebark";

    @Override
    public void onInitialize() {
        nazario.treebark.registry.BarkRegistry.register();
        nazario.treebark.registry.ItemRegistry.register();
        nazario.treebark.registry.ItemGroupRegistry.register();
    }
}
