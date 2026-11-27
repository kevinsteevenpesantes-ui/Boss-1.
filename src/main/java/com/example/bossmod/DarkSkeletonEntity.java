package com.example.bossmod;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.AbstractSkeletonEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.World;

/**
 * Esqueleto oscuro: arco normal, flechas con Lentitud y mucha velocidad de movimiento.
 */
public class DarkSkeletonEntity extends AbstractSkeletonEntity {

    // ---- Ajustes (cambia a tu gusto) ----
    private static final double MOVE_SPEED = 0.40;      // esqueleto vanilla = 0.25
    private static final int SLOWNESS_TICKS = 140;      // 7 s
    private static final int SLOWNESS_AMPLIFIER = 0;    // 0 = Lentitud I

    public DarkSkeletonEntity(EntityType<? extends AbstractSkeletonEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return AbstractSkeletonEntity.createAbstractSkeletonAttributes()
                .add(EntityAttributes.MOVEMENT_SPEED, MOVE_SPEED);
    }

    @Override
    protected void initEquipment(Random random, LocalDifficulty localDifficulty) {
        this.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Items.BOW));
    }

    @Override
    public void shootAt(LivingEntity target, float pullProgress) {
        super.shootAt(target, pullProgress);

        // Aplica Lentitud al objetivo al impactar o en la lógica de ataque a distancia
        // Nota: si quieres aplicarlo directamente a la entidad flecha, revisa el método
        // protegido de creación de flecha de AbstractSkeletonEntity en tu IDE/mappings.
        if (!this.getWorld().isClient) {
            target.addStatusEffect(
                    new StatusEffectInstance(StatusEffects.SLOWNESS, SLOWNESS_TICKS, SLOWNESS_AMPLIFIER),
                    this
            );
        }
    }

    @Override
    protected SoundEvent getStepSound() {
        return SoundEvents.ENTITY_SKELETON_STEP;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_SKELETON_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_SKELETON_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_SKELETON_DEATH;
    }
}
