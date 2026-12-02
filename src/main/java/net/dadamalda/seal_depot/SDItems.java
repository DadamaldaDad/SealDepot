package net.dadamalda.seal_depot;

import com.ninni.dye_depot.registry.DDDyes;
import io.github.mortuusars.envelope.Envelope;
import io.github.mortuusars.envelope.world.item.SealStampItem;
import io.github.mortuusars.envelope.world.item.component.seal.SealMaterial;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.EitherHolder;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SDItems {
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Seal_depot.MODID);

    public static final DeferredItem<SealStampItem> MAROON_SEAL_STAMP = registerStamp(DDDyes.MAROON.get());
    public static final DeferredItem<SealStampItem> ROSE_SEAL_STAMP = registerStamp(DDDyes.ROSE.get());
    public static final DeferredItem<SealStampItem> CORAL_SEAL_STAMP = registerStamp(DDDyes.CORAL.get());
    public static final DeferredItem<SealStampItem> INDIGO_SEAL_STAMP = registerStamp(DDDyes.INDIGO.get());
    public static final DeferredItem<SealStampItem> NAVY_SEAL_STAMP = registerStamp(DDDyes.NAVY.get());
    public static final DeferredItem<SealStampItem> SLATE_SEAL_STAMP = registerStamp(DDDyes.SLATE.get());
    public static final DeferredItem<SealStampItem> OLIVE_SEAL_STAMP = registerStamp(DDDyes.OLIVE.get());
    public static final DeferredItem<SealStampItem> AMBER_SEAL_STAMP = registerStamp(DDDyes.AMBER.get());
    public static final DeferredItem<SealStampItem> BEIGE_SEAL_STAMP = registerStamp(DDDyes.BEIGE.get());
    public static final DeferredItem<SealStampItem> TEAL_SEAL_STAMP = registerStamp(DDDyes.TEAL.get());
    public static final DeferredItem<SealStampItem> MINT_SEAL_STAMP = registerStamp(DDDyes.MINT.get());
    public static final DeferredItem<SealStampItem> AQUA_SEAL_STAMP = registerStamp(DDDyes.AQUA.get());
    public static final DeferredItem<SealStampItem> VERDANT_SEAL_STAMP = registerStamp(DDDyes.VERDANT.get());
    public static final DeferredItem<SealStampItem> FOREST_SEAL_STAMP = registerStamp(DDDyes.FOREST.get());
    public static final DeferredItem<SealStampItem> GINGER_SEAL_STAMP = registerStamp(DDDyes.GINGER.get());
    public static final DeferredItem<SealStampItem> TAN_SEAL_STAMP = registerStamp(DDDyes.TAN.get());

    public static DeferredItem<SealStampItem> registerStamp(DyeColor color) {
        ResourceKey<SealMaterial> material = SealMaterial.fromDyeColor(color);
        if(material == null) throw new RuntimeException("Failed to register stamp for "+color);
        DeferredItem<SealStampItem> item = ITEMS.register(
                color+"_seal_stamp", () -> new SealStampItem(
                        new Item.Properties()
                                .stacksTo(1)
                                .component(Envelope.DataComponents.SEAL_STAMP_MATERIAL, new EitherHolder<>(material))
                )
        );
        Envelope.Items.DYED_SEAL_STAMPS.put(color, item);
        return item;
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
