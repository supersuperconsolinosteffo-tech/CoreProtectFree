package dev.chronicle.serialize;

import dev.chronicle.model.PayloadCodec;
import java.util.LinkedHashMap;
import java.util.Map;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import org.bukkit.DyeColor;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Cat;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Horse;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Sheep;
import org.bukkit.entity.Slime;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.Villager;
import org.bukkit.entity.Wolf;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

/**
 * Captures the reconstructible state of an entity through the public API.
 *
 * <p>Scope is explicit: type, name, age, equipment, and the common type-specific traits
 * that determine what the entity <em>is</em> to a player. Traits that Bukkit does not
 * expose (arbitrary vanilla NBT) are not captured, and the recovery engine reports entity
 * restoration as best-effort rather than claiming a byte-exact resurrection.</p>
 */
public final class EntityCodec {

    private static final GsonComponentSerializer GSON = GsonComponentSerializer.gson();

    private EntityCodec() {
    }

    public static byte[] capture(Entity entity) {
        if (entity == null) {
            return null;
        }
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("type", entity.getType().name());
        Component name = entity.customName();
        if (name != null) {
            m.put("name", GSON.serialize(name));
        }
        m.put("nameVisible", entity.isCustomNameVisible());
        m.put("silent", entity.isSilent());
        m.put("glowing", entity.isGlowing());
        m.put("gravity", entity.hasGravity());
        m.put("invulnerable", entity.isInvulnerable());

        if (entity instanceof Ageable ageable) {
            m.put("adult", ageable.isAdult());
            m.put("age", ageable.getAge());
        }
        if (entity instanceof LivingEntity living) {
            EntityEquipment eq = living.getEquipment();
            if (eq != null) {
                for (EquipmentSlot slot : EquipmentSlot.values()) {
                    try {
                        byte[] item = ItemCodec.encode(eq.getItem(slot));
                        if (item != null) {
                            m.put("eq_" + slot.name(), item);
                        }
                    } catch (IllegalArgumentException ignored) {
                        // Some entity types reject certain equipment slots.
                    }
                }
            }
        }
        if (entity instanceof Villager villager) {
            m.put("profession", villager.getProfession().name());
            m.put("villagerType", villager.getVillagerType().name());
            m.put("level", villager.getVillagerLevel());
            m.put("experience", villager.getVillagerExperience());
        }
        if (entity instanceof Slime slime) {
            m.put("size", slime.getSize());
        }
        if (entity instanceof Sheep sheep) {
            m.put("sheared", sheep.isSheared());
            if (sheep.getColor() != null) {
                m.put("color", sheep.getColor().name());
            }
        }
        if (entity instanceof Horse horse) {
            m.put("horseColor", horse.getColor().name());
            m.put("horseStyle", horse.getStyle().name());
        }
        if (entity instanceof Wolf wolf) {
            if (wolf.getCollarColor() != null) {
                m.put("collar", wolf.getCollarColor().name());
            }
            m.put("tamed", wolf.isTamed());
        }
        if (entity instanceof Cat cat) {
            if (cat.getCollarColor() != null) {
                m.put("collar", cat.getCollarColor().name());
            }
            m.put("tamed", cat.isTamed());
            m.put("catType", cat.getCatType().getKey().toString());
        }
        if (entity instanceof Tameable tameable && tameable.getOwnerUniqueId() != null) {
            m.put("owner", tameable.getOwnerUniqueId().toString());
        }
        if (entity instanceof ArmorStand stand) {
            m.put("arms", stand.hasArms());
            m.put("basePlate", stand.hasBasePlate());
            m.put("small", stand.isSmall());
            m.put("marker", stand.isMarker());
            m.put("visible", stand.isVisible());
        }
        if (entity instanceof ItemFrame frame) {
            m.put("frameItem", ItemCodec.encode(frame.getItem()));
            m.put("rotation", frame.getRotation().name());
        }
        return PayloadCodec.encode(m);
    }

    /** Applies captured traits to a freshly spawned entity. */
    public static void apply(Entity entity, byte[] data) {
        if (entity == null || data == null || data.length == 0) {
            return;
        }
        Map<String, Object> m = PayloadCodec.decode(data);
        String name = PayloadCodec.str(m, "name");
        if (name != null) {
            entity.customName(GSON.deserialize(name));
        }
        entity.setCustomNameVisible(PayloadCodec.bool(m, "nameVisible", false));
        entity.setSilent(PayloadCodec.bool(m, "silent", false));
        entity.setGlowing(PayloadCodec.bool(m, "glowing", false));
        entity.setGravity(PayloadCodec.bool(m, "gravity", true));
        entity.setInvulnerable(PayloadCodec.bool(m, "invulnerable", false));

        if (entity instanceof Ageable ageable) {
            if (PayloadCodec.bool(m, "adult", true)) {
                ageable.setAdult();
            } else {
                ageable.setBaby();
            }
            ageable.setAge((int) PayloadCodec.num(m, "age", 0));
        }
        if (entity instanceof LivingEntity living) {
            EntityEquipment eq = living.getEquipment();
            if (eq != null) {
                for (EquipmentSlot slot : EquipmentSlot.values()) {
                    byte[] item = PayloadCodec.bytes(m, "eq_" + slot.name());
                    if (item != null) {
                        try {
                            eq.setItem(slot, ItemCodec.decode(item));
                        } catch (IllegalArgumentException ignored) {
                            // Slot not supported by this entity type.
                        }
                    }
                }
            }
        }
        if (entity instanceof Villager villager) {
            String profession = PayloadCodec.str(m, "profession");
            if (profession != null) {
                try {
                    villager.setProfession(Villager.Profession.valueOf(profession));
                } catch (IllegalArgumentException ignored) {
                    // Unknown profession from another version.
                }
            }
            String type = PayloadCodec.str(m, "villagerType");
            if (type != null) {
                try {
                    villager.setVillagerType(Villager.Type.valueOf(type));
                } catch (IllegalArgumentException ignored) {
                    // Unknown biome type.
                }
            }
            villager.setVillagerLevel((int) PayloadCodec.num(m, "level", 1));
            villager.setVillagerExperience((int) PayloadCodec.num(m, "experience", 0));
        }
        if (entity instanceof Slime slime) {
            slime.setSize((int) PayloadCodec.num(m, "size", 1));
        }
        if (entity instanceof Sheep sheep) {
            sheep.setSheared(PayloadCodec.bool(m, "sheared", false));
            String color = PayloadCodec.str(m, "color");
            if (color != null) {
                try {
                    sheep.setColor(DyeColor.valueOf(color));
                } catch (IllegalArgumentException ignored) {
                    // Keep default colour.
                }
            }
        }
        if (entity instanceof Horse horse) {
            String color = PayloadCodec.str(m, "horseColor");
            String style = PayloadCodec.str(m, "horseStyle");
            try {
                if (color != null) {
                    horse.setColor(Horse.Color.valueOf(color));
                }
                if (style != null) {
                    horse.setStyle(Horse.Style.valueOf(style));
                }
            } catch (IllegalArgumentException ignored) {
                // Keep default appearance.
            }
        }
        if (entity instanceof Wolf wolf) {
            String collar = PayloadCodec.str(m, "collar");
            if (collar != null) {
                try {
                    wolf.setCollarColor(DyeColor.valueOf(collar));
                } catch (IllegalArgumentException ignored) {
                    // Keep default collar.
                }
            }
            wolf.setTamed(PayloadCodec.bool(m, "tamed", false));
        }
        if (entity instanceof Cat cat) {
            String collar = PayloadCodec.str(m, "collar");
            if (collar != null) {
                try {
                    cat.setCollarColor(DyeColor.valueOf(collar));
                } catch (IllegalArgumentException ignored) {
                    // Keep default collar.
                }
            }
            cat.setTamed(PayloadCodec.bool(m, "tamed", false));
        }
        if (entity instanceof ArmorStand stand) {
            stand.setArms(PayloadCodec.bool(m, "arms", false));
            stand.setBasePlate(PayloadCodec.bool(m, "basePlate", true));
            stand.setSmall(PayloadCodec.bool(m, "small", false));
            stand.setMarker(PayloadCodec.bool(m, "marker", false));
            stand.setVisible(PayloadCodec.bool(m, "visible", true));
        }
        if (entity instanceof ItemFrame frame) {
            byte[] item = PayloadCodec.bytes(m, "frameItem");
            if (item != null) {
                frame.setItem(ItemCodec.decode(item));
            }
            String rotation = PayloadCodec.str(m, "rotation");
            if (rotation != null) {
                try {
                    frame.setRotation(org.bukkit.Rotation.valueOf(rotation));
                } catch (IllegalArgumentException ignored) {
                    // Keep default rotation.
                }
            }
        }
    }

    public static EntityType typeOf(byte[] data) {
        if (data == null) {
            return null;
        }
        String type = PayloadCodec.str(PayloadCodec.decode(data), "type");
        if (type == null) {
            return null;
        }
        try {
            return EntityType.valueOf(type);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
