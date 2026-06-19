package shift.mceconomy3compat;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import shift.mceconomy3.api.MCEconomyAPI;

public class ItemCoin extends Item {

    public ItemCoin() {
        this.setCreativeTab(CreativeTabs.MISC);
        //this.setMaxDamage(Integer.MAX_VALUE);
        this.setHasSubtypes(true);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void getSubItems(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (!this.isInCreativeTab(tab)) return;
        items.add(new ItemStack(this, 1, 1));
        items.add(new ItemStack(this, 1, 5));
        items.add(new ItemStack(this, 1, 10));
        items.add(new ItemStack(this, 1, 50));
        items.add(new ItemStack(this, 1, 100));
        items.add(new ItemStack(this, 1, 500));
        items.add(new ItemStack(this, 1, 1000));
        items.add(new ItemStack(this, 1, 5000));
        items.add(new ItemStack(this, 1, 10000));
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World worldIn, EntityPlayer playerIn, EnumHand hand) {
        ItemStack itemStackIn = playerIn.getHeldItem(hand);
        int value = itemStackIn.getItemDamage();

        if (!playerIn.capabilities.isCreativeMode) {
            itemStackIn.shrink(1);
        }

        if (!worldIn.isRemote) {
            MCEconomyAPI.addPlayerMP(playerIn, value, false);
        }

        return new ActionResult<ItemStack>(EnumActionResult.SUCCESS, itemStackIn);
    }

    @Override
    public int getMetadata(ItemStack stack) {
        return 0;
    }

}
