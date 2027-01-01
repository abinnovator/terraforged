package terrafored.modid;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.cow.Cow;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

import java.util.Objects;

// This comment below is the old code for the non rideable mob :D
// public class OstrichEntity extends Animal {
//    public OstrichEntity(EntityType<? extends Animal> type, Level world) {
//        super(type, world);
//    }
//
//    @Override
//    public boolean isFood(ItemStack itemStack) {
//        return false;
//    }
//
//    @Override
//    public void tick() {
//        super.tick();
//        // Add custom behavior for the ostrich here
//    }
//  Create attributes for the ostrich to have KJDJSDNDN
//    public static AttributeSupplier.Builder createAttributes() {
//        return Animal.createMobAttributes()
//                .add(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH, 20.0D)
//                .add(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE, 4.0D)
//                .add(Attributes.TEMPT_RANGE, 10.0D)
//                .add(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED, 0.5D);
//    }
//
//    @Override
//    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
//        return null;
//    }
//
//    // Give it stuff to do
//
//    @Override
//    protected void registerGoals() {
//        this.goalSelector.addGoal(0, new TemptGoal(this, 1.0D, Ingredient.of(Items.APPLE), false));
//        this.goalSelector.addGoal(1, new RandomStrollGoal(this, 1));
//        this.goalSelector.addGoal(1, new HostileModHideGoal(this, 8f));
//        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Cow.class, 4));
//        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
//    }
//
//    private static final EntityDataAccessor<Boolean> IS_HIDING = net.minecraft.network.syncher.SynchedEntityData.defineId(OstrichEntity.class, net.minecraft.network.syncher.EntityDataSerializers.BOOLEAN);
//    @Override
//    protected void defineSynchedData(SynchedEntityData.Builder builder) {
//        super.defineSynchedData(builder);
//        builder.define(IS_HIDING, false);
//    }
//    public boolean isHiding() {
//        return this.entityData.get(IS_HIDING);
//    }
//    public void setHiding(boolean hiding) {
//        this.entityData.set(IS_HIDING, hiding);
//    }
//}

public class OstrichEntity extends AbstractHorse {
    public OstrichEntity(EntityType<? extends AbstractHorse> type, Level world) {
        super(type, world);
        // Determine the view control based on whether the ostrich is being ridden or not
//        this.lookControl = new OstrichViewControl();
        // Determine the movement of the ostrich according to whether its being ridden or not
//        this.moveControl = new OstrichMoveControl();
    }

    @Override
    public boolean isFood(ItemStack itemStack) {
        return itemStack.is(ModItems.BAOBAB_FRUIT_ITEM);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide() && this.tickCount % 40 == 0) {
            Terraforged.LOGGER.info("alive={} baby={} tamed={} canSaddle={} saddled={}",
                    this.isAlive(), this.isBaby(), this.isTamed(),
                    this.canUseSlot(net.minecraft.world.entity.EquipmentSlot.SADDLE),
                    this.isSaddled());
        }
    }
    @Override
    public boolean isTamed() {
        return true;
    }
    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (player.isSecondaryUseActive() && !this.isBaby()) {
            this.openCustomInventoryScreen(player);
            return InteractionResult.SUCCESS;
        }

        InteractionResult result = stack.interactLivingEntity(player, this, hand);
        if (result.consumesAction()) return result;
        if (this.isFood(stack)) return this.fedFood(player, stack);

        if (!this.isBaby()) {
            this.doPlayerRide(player);
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public void openCustomInventoryScreen(final Player player) {
        if (!this.level().isClientSide() && (!this.isVehicle() || this.hasPassenger(player)) && this.isTamed()) {
            player.openHorseInventory(this, this.inventory);
        }
    }
    @Override
    public boolean canMate(Animal partner) {
        return partner != this && partner instanceof OstrichEntity other && this.canParent() && other.canParent();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AbstractHorse.createBaseHorseAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.ATTACK_DAMAGE, 4.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.5D);
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return TerraforgedEntityTypes.OSTRICH.create(level, EntitySpawnReason.BREEDING);
    }


    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new BreedGoal(this, 1.0D));
        this.goalSelector.addGoal(1, new TemptGoal(this, 1.0D, Ingredient.of(Items.APPLE), false));
        this.goalSelector.addGoal(1, new HostileModHideGoal(this, 8f));
        this.goalSelector.addGoal(2, new RandomStrollGoal(this, 1));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Cow.class, 4));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
    }
    // View and move controls
//    private class OstrichViewControl extends LookControl {
//        public OstrichViewControl() {
//            Objects.requireNonNull(OstrichEntity.this);
//            super(OstrichEntity.this);
//        }
//
//        public void tick() {
//            if (!OstrichEntity.this.hasControllingPassenger()) {
//                super.tick();
//            }
//
//        }
//    }
//    private class OstrichMoveControl extends MoveControl {
//        public OstrichMoveControl() {
//            super(OstrichEntity.this);
//        }
//
//        public void tick() {
//            if (!OstrichEntity.this.hasControllingPassenger()) {
//                super.tick();
//            }
//
//        }
//    }



    // Adding the variables to allow the ostrich to hide when hostile mobs are nearby!
    private static final EntityDataAccessor<Boolean> IS_HIDING = net.minecraft.network.syncher.SynchedEntityData.defineId(OstrichEntity.class, net.minecraft.network.syncher.EntityDataSerializers.BOOLEAN);
    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(IS_HIDING, false);
    }
    public boolean isHiding() {
        return this.entityData.get(IS_HIDING);
    }
    public void setHiding(boolean hiding) {
        this.entityData.set(IS_HIDING, hiding);
    }

}