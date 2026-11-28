package net.slightlytango.journeymapnicknamefixer;
import journeymap.api.v2.client.IClientAPI;
import journeymap.api.v2.client.IClientPlugin;
import journeymap.api.v2.common.JourneyMapPlugin;
import journeymap.api.v2.common.event.ClientEventRegistry;
import journeymap.api.v2.common.event.CommonEventRegistry;
import journeymap.api.v2.client.event.EntityRadarUpdateEvent;
import journeymap.api.v2.client.display.Context;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;

@JourneyMapPlugin(apiVersion = "2.0.0")
public class JourneyMapHandler implements IClientPlugin {
    private static JourneyMapHandler INSTANCE;

    private IClientAPI jmAPI;

    public JourneyMapHandler()
    {
        INSTANCE = this;
    }

    public static JourneyMapHandler getInstance()
    {
        return INSTANCE;
    }

    @Override
    public void initialize(final IClientAPI jmAPI)
    {
        this.jmAPI = jmAPI;

        this.INSTANCE = this;
        INSTANCE.register();

        // Hand the API to the loader-agnostic handlers; loader dispatchers will
        // forward sleep/chunk events into them.
        //BedWaypointHandler.setApi(jmAPI);
        //SlimeChunkOverlayHandler.setApi(jmAPI);

        //ExampleMod.LOGGER.info("Initialized %s", getClass().getName());
    }

    public void register()
    {
        /*CommonEventRegistry.WAYPOINT_EVENT.subscribe(ExampleMod.MODID, CommonEventListener::onWaypoint);
        CommonEventRegistry.WAYPOINT_GROUP_EVENT.subscribe(ExampleMod.MODID, CommonEventListener::onWaypointGroup);
        CommonEventRegistry.WAYPOINT_GROUP_TRANSFER_EVENT.subscribe(ExampleMod.MODID, CommonEventListener::onWaypointGroupTransfer);
        CommonEventRegistry.DEATH_WAYPOINT_EVENT.subscribe(ExampleMod.MODID, CommonEventListener::onDeathWaypoint);*/
        ClientEventRegistry.ENTITY_RADAR_UPDATE_EVENT.subscribe(JourneyMapNicknameFixer.MODID, this::onRadarEntityUpdate);
    }

    private void onRadarEntityUpdate(EntityRadarUpdateEvent event)
    {
        try {
            if (event.getActiveUiState().ui.equals(Context.UI.Minimap))
            {
                Entity entity = event.getWrappedEntity().getEntityRef().get();
                EntityType entityType = entity.getType();

                String name = event.getWrappedEntity().getEntityRef().get().getName().getString();
                if (event.getType() == EntityRadarUpdateEvent.EntityType.PLAYER)
                {
                    ServerPlayer player = (ServerPlayer)event.getWrappedEntity().getEntityRef().get();
                    event.getWrappedEntity().setCustomName(player.getDisplayName());
                }
            }
        } catch(Exception e) {

        }
    }

    @Override
    public String getModId()
    {
        return JourneyMapNicknameFixer.MODID;
    }

    public IClientAPI getApi()
    {
        return jmAPI;
    }

    /*public ClientProperties getClientProperties()
    {
        return JourneyMapHandler.INSTANCE == null ? null : JourneyMapHandler.INSTANCE.getClientProperties();
    }*/
}
