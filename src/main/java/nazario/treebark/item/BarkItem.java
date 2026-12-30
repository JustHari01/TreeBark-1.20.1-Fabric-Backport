package nazario.treebark.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.registry.Registries;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;

public class BarkItem extends Item {
    public BarkReference reference;
    public BarkItem(Settings settings, BarkReference reference) {
        super(settings);
        this.reference = reference;
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        var world=context.getWorld();
        var pos=context.getBlockPos();
        BlockState state=world.getBlockState(pos);
        Identifier restored=reference.map.get(Registries.BLOCK.getId(state.getBlock()));
        if(restored==null) return ActionResult.FAIL;
        if(world.isClient) return ActionResult.SUCCESS;
        if(!world.setBlockState(pos,Registries.BLOCK.get(restored).getStateWithProperties(state)))
            return ActionResult.FAIL;
        if(context.getPlayer()==null || !context.getPlayer().getAbilities().creativeMode)
            context.getStack().decrement(1);
        return ActionResult.SUCCESS;
    }
}
