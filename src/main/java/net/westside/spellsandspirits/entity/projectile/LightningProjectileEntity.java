package net.westside.spellsandspirits.entity.projectile;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.world.World;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animatable.manager.AnimatableManager;
import software.bernie.geckolib.animatable.processing.AnimationController;
import software.bernie.geckolib.animatable.processing.AnimationTest;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

public class LightningProjectileEntity extends PersistentProjectileEntity implements GeoEntity {

    private static final RawAnimation IDLE_ANIM = RawAnimation.begin().thenLoop("idle");
    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    // ✅ Factory constructor — required for FabricEntityTypeBuilder
    public LightningProjectileEntity(EntityType<LightningProjectileEntity> type, World world) {
        super(type, world);
    }

    // ✅ Optional constructor for manual spawning
    public LightningProjectileEntity(EntityType<LightningProjectileEntity> type, World world, LivingEntity owner) {
        super(type, world);
        this.setOwner(owner);
        this.setPosition(owner.getX(), owner.getEyeY() - 0.1, owner.getZ());
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>("controller", 5, this::idleAnimationController));
    }

    protected <E extends GeoAnimatable> PlayState idleAnimationController(AnimationTest<E> test) {
        return test.setAndContinue(IDLE_ANIM);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return geoCache;
    }

    @Override
    protected ItemStack getDefaultItemStack() {
        return ItemStack.EMPTY;
    }

    @Override
    protected void onEntityHit(EntityHitResult hitResult) {
        super.onEntityHit(hitResult);
        if (this.getWorld() instanceof ServerWorld serverWorld) {
            hitResult.getEntity().damage(serverWorld, serverWorld.getDamageSources().lightningBolt(), 8.0F);
            this.discard();
        }
    }

    @Override
    protected void onBlockHit(BlockHitResult hitResult) {
        super.onBlockHit(hitResult);
        if (this.getWorld() instanceof ServerWorld serverWorld) {
            var lightning = new net.minecraft.entity.LightningEntity(EntityType.LIGHTNING_BOLT, serverWorld);
            lightning.refreshPositionAfterTeleport(hitResult.getPos());
            serverWorld.spawnEntity(lightning);
            this.discard();
        }
    }
}
