package nazario.treebark.registry;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.*;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ItemGroupRegistry {
    public static void register() {
        Registry.register(Registries.ITEM_GROUP,new Identifier("treebark","bark_tab"),FabricItemGroup.builder()
            .displayName(Text.translatable("itemGroup.treebark.bark_tab"))
            .icon(()->new ItemStack(Registries.ITEM.get(new Identifier("treebark","oak_bark"))))
            .entries((context,entries)->BarkRegistry.references.forEach(ref->entries.add(Registries.ITEM.get(ref.registryName))))
            .build());
    }
}
