package ci.xyz.s125371.grapple_hook;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main implements ModInitializer {
	public static final Logger LOGGER = LoggerFactory.getLogger("grapple-hook");
	@Override
	public void onInitialize() {
		UseItemCallback.EVENT.register((player, level, hand) -> {
			ItemStack stack = player.getItemInHand(hand);
			if (stack.is(Items.FISHING_ROD) && player.fishing != null) {
				FishingHook hook = player.fishing;
				Component customName = stack.get(DataComponents.CUSTOM_NAME);
				boolean isGrappleHook = customName != null && customName.getString().equalsIgnoreCase("Grapple Hook");

				boolean hitSomething = hook.onGround() || hook.horizontalCollision || hook.verticalCollision || hook.getHookedIn() != null;

				if (isGrappleHook && hitSomething && !hook.isInWater()) {
					// Launch
					Vec3 diff = hook.position().subtract(player.position());
					Vec3 pull = diff.normalize().scale(1.5).add(0, 0.35, 0);

					player.setDeltaMovement(pull);
					player.hurtMarked = true;
					player.fallDistance = 0.0F;


					if (!level.isClientSide()) {
						player.getCooldowns().addCooldown(stack, 30);
						stack.setDamageValue(stack.getDamageValue() + 2);
						if (stack.getDamageValue() >= stack.getMaxDamage()) {
							stack.shrink(1);
						}
						hook.discard();

					}
					return InteractionResult.SUCCESS;
				}
			};
			return InteractionResult.PASS;
		});
	}
}