package nazario.treebark.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.*;
import nazario.treebark.registry.ItemRegistry;
import net.minecraft.block.*;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AxeItem.class)
public abstract class AxeItemMixin {
    @WrapOperation(method="useOnBlock",at=@At(value="INVOKE",target="Lnet/minecraft/world/World;setBlockState(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;I)Z"))
    private boolean treebark$strip(World world,BlockPos pos,BlockState state,int flags,Operation<Boolean> original) {
        var old=world.getBlockState(pos);
        boolean changed=original.call(world,pos,state,flags);
        if(changed && !world.isClient) {
            var bark=ItemRegistry.itemMap.get(Registries.BLOCK.getId(old.getBlock()));
            if(bark!=null) Block.dropStack(world,pos,new ItemStack(bark));
        }
        return changed;
    }
}
