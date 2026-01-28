package slp.hytale.engine.hytale;

import com.google.gson.JsonObject;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.math.vector.Location;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.math.vector.Vector3f;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.modules.entity.teleport.Teleport;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

public class HytaleUtil {

    public static PlayerRef convertPlayerRef(Ref<EntityStore> ref) {
        return ref.getStore().getComponent(ref, PlayerRef.getComponentType());
    }

    public static Player convertPlayer(Ref<EntityStore> ref) {
        return ref.getStore().getComponent(ref, Player.getComponentType());
    }

    public static void teleportPlayer(PlayerRef p, Location loc) {
        Teleport teleport = Teleport.createForPlayer(Universe.get().getWorld(loc.getWorld()), loc.toTransform());
        Store<EntityStore> pStore = p.getReference().getStore();
        pStore.addComponent(p.getReference(), Teleport.getComponentType(), teleport);
    }

    public static JsonObject locationToJSON(Location loc) {
        Vector3d xyz = loc.getPosition();
        Vector3f pyr = loc.getRotation();

        JsonObject json = new JsonObject();
        json.addProperty("world", loc.getWorld());
        json.addProperty("x", xyz.getX());
        json.addProperty("y", xyz.getY());
        json.addProperty("z", xyz.getZ());
        json.addProperty("pitch", pyr.getPitch());
        json.addProperty("yaw", pyr.getYaw());
        json.addProperty("roll", 0);

        return json;
    }

    public static Location jsonToLocation(JsonObject obj) {
        Location loc = new Location();

        loc.setWorld(
                obj.get("world").getAsString()
        );
        loc.setPosition(
                new Vector3d(
                        obj.get("x").getAsDouble(),
                        obj.get("y").getAsDouble(),
                        obj.get("z").getAsDouble()
                )
        );
        loc.setRotation(
                new Vector3f(
                        obj.get("pitch").getAsFloat(),
                        obj.get("yaw").getAsFloat(),
                        0
                )
        );

        return loc;
    }

}
