package net.dadamalda.seal_depot;

import com.ninni.dye_depot.registry.DDDyes;
import io.github.mortuusars.envelope.Envelope;
import io.github.mortuusars.envelope.world.item.component.seal.SealMaterial;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

public class SDSealMaterials {
    public static void register() {
        for(DDDyes dye : DDDyes.values()) {
            SealMaterial.WAX_COLORS.put(
                    dye.get(),
                    ResourceKey.create(
                            Envelope.Registries.SEAL_MATERIAL,
                            ResourceLocation.fromNamespaceAndPath(Seal_depot.MODID, dye+"_wax")
                    )
            );
        }
    }
}
