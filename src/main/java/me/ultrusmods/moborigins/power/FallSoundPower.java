package me.ultrusmods.moborigins.power;

import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import me.ultrusmods.moborigins.register.MobOriginsPowerFactories;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/** {DOCS}
    NAME: Fall Sounds
    DESC: Changes the entity's fall sounds.
    PARAMS:
        - {distance} {int} {https://origins.readthedocs.io/en/latest/types/data_types/integer/} {4}  {The distance the entity must fall to play the big fall sound.}
        - {small_fall_sound} {sound_event} {https://origins.readthedocs.io/en/latest/types/data_types/sound_event/} {entity.generic.small_fall}  {The sound to play when the entity falls a small distance.}
        - {big_fall_sound} {sound_event} {https://origins.readthedocs.io/en/latest/types/data_types/sound_event/} {entity.generic.big_fall}  {The sound to play when the entity falls a big distance.}
    EXAMPLE:
{
  "type": "moborigins:fall_sounds",
  "big_fall_sound": "minecraft:entity.slime.squish",
  "small_fall_sound": "minecraft:entity.slime.squish_small"
}
    POWER_DESC: Changes the entity's fall sounds to the slimes squish sounds.
 */
public class FallSoundPower extends PowerType {

    public static final TypedDataObjectFactory<FallSoundPower> DATA_FACTORY = PowerType.createConditionedDataFactory(
            new SerializableData()
                    .add("distance", SerializableDataTypes.INT, 4)
                    .add("small_fall_sound", SerializableDataTypes.SOUND_EVENT, SoundEvents.ENTITY_GENERIC_SMALL_FALL)
                    .add("big_fall_sound", SerializableDataTypes.SOUND_EVENT, SoundEvents.ENTITY_GENERIC_BIG_FALL),
            (data, condition) -> new FallSoundPower(
                    data.get("distance"),
                    data.get("small_fall_sound"),
                    data.get("big_fall_sound"),
                    condition
            ),
            (powerType, serializableData) -> serializableData.instance()
                    .set("distance", powerType.distance)
                    .set("small_fall_sound", powerType.smallSound)
                    .set("big_fall_sound", powerType.bigSound)
    );

    private final int distance;
    private final SoundEvent smallSound;
    private final SoundEvent bigSound;

    public FallSoundPower(int distance, SoundEvent smallSound, SoundEvent bigSound, Optional<EntityCondition> condition) {
        super(condition);
        this.distance = distance;
        this.smallSound = smallSound;
        this.bigSound = bigSound;
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.FALL_SOUNDS;
    }

    public int getDistance() {
        return distance;
    }

    public SoundEvent getBigSound() {
        return bigSound;
    }

    public SoundEvent getSmallSound() {
        return smallSound;
    }
}
