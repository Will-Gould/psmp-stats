package org.pacificsmp.psmpstats.event;

import dev.architectury.event.EventResult;
import dev.architectury.event.events.common.BlockEvent;
import dev.architectury.utils.value.IntValue;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.pacificsmp.psmpstats.PsmpStats;
import org.pacificsmp.psmpstats.database.service.Services;

public class BlockBreakEvent {

    public static void registerEvent() {
        BlockEvent.BREAK.register((Level level, BlockPos pos, BlockState state, ServerPlayer player, @Nullable IntValue xp) -> {

            if(!state.getBlock().equals(Blocks.DIAMOND_ORE) && !state.getBlock().equals(Blocks.DEEPSLATE_DIAMOND_ORE)) {
                return EventResult.pass();
            }

            //Make sure the player is holding the correct tool
            if(!player.getItemHeldByArm(HumanoidArm.RIGHT).isCorrectToolForDrops(state)) {
                return EventResult.pass();
            }

            // Check if the tool has silk touch enchantment
            var enchantments = player.getItemInHand(InteractionHand.MAIN_HAND).getEnchantments().entrySet();
            for (var entry : enchantments) {
                if(entry.getKey().is(Enchantments.SILK_TOUCH.identifier())) {
                    return EventResult.pass();
                }
            }

            Services.PLAYER.incrementDiamondsMined(player.getUUID());

            return EventResult.pass();
        });

    }

}
