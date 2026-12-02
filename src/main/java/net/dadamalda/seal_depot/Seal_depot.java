package net.dadamalda.seal_depot;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Seal_depot.MODID)
public class Seal_depot {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "seal_depot";

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public Seal_depot(IEventBus modEventBus, ModContainer modContainer) {
        SDSealMaterials.register();
        SDItems.register(modEventBus);
    }
}
