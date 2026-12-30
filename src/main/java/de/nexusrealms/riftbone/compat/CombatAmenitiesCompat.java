package de.nexusrealms.riftbone.compat;

import com.mojang.serialization.Codec;
import de.nexusrealms.riftbone.Riftbone;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class CombatAmenitiesCompat {

    public static EquipmentSlot backslot;
    public static EquipmentSlot beltslot;

    public static final DataComponentType<Boolean> SAVED_CA_SLOT = DataComponentType.<Boolean>builder().persistent(Codec.BOOL).build(); // true == backslot, false == belt.  it stupid but saves 3 bytes...
        public static void init(){
        if(Riftbone.isCALoaded){
            Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, Identifier.fromNamespaceAndPath(Riftbone.MOD_ID, "saved_ca_slot"), SAVED_CA_SLOT);
            backslot = Enum.valueOf(EquipmentSlot.class,"COMBATAMENITIES_BACKSLOT");
            beltslot = Enum.valueOf(EquipmentSlot.class,"COMBATAMENITIES_BELTSLOT");
        }
    }

    public static void addCASlotsToGrave(SimpleContainer graveInventory, Player player) {
        if (!Riftbone.isCALoaded) {
            return;
        }
        ItemStack backslotItem = player.getItemBySlot(backslot);
        backslotItem.set(SAVED_CA_SLOT, true);
        graveInventory.addItem(backslotItem);
        ItemStack beltslotItem = player.getItemBySlot(beltslot);
        beltslotItem.set(SAVED_CA_SLOT, false);
        graveInventory.addItem(beltslotItem);
        //stack.set(Riftbone.SAVED_SLOT, slot); //this is how we do placement stuff
//      graveInstance.addStack(player.getItemBySlot(EquipmentSlot.COMBATAMENITIES_XYZSLOT),sizeOfItemsInGraveInventrory); //this is how it would work if this would be used officially or via compat mixin from other mod.
    }
    public static boolean handleQuickLoot(ItemStack stack, Player player) {
            if (!Riftbone.isCALoaded) {
                return false;
            }
            if(stack.has(SAVED_CA_SLOT)){
                if(Boolean.TRUE.equals(stack.get(SAVED_CA_SLOT))) {//intellij says to do the boolean.true.equals part, idk :)
                    player.setItemSlot(backslot, stack);
                }else{
                    player.setItemSlot(beltslot, stack);
                }
                stack.remove(SAVED_CA_SLOT);
                return true;
            }
            return false;
    }
}
