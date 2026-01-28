package slp.hytale.engine;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import slp.hytale.engine.color.HexColor;

import javax.annotation.Nonnull;
import java.awt.*;

public class SLPEngine extends JavaPlugin {

    public static final Message PREFIX = HexColor.builder("SLPEngine").hueDimension(0.5f, 0.825f).saturationDimension(1, 0.25f).convertToFadeMessage()
            .insert(Message.raw(" " + SLPUtils.PREFIX_ARROW + " ").color(Color.WHITE).bold(false));
    private static SLPEngine instance;
    private static HytaleLogger hytaleLogger;

    public SLPEngine(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        super.setup();
        instance = this;
        hytaleLogger = HytaleLogger.getLogger();

        getHytaleLogger().atInfo().log("SLPEngine Enabled!");
    }

    @Override
    protected void shutdown() {
        super.shutdown();

        getHytaleLogger().atInfo().log("SLPEngine Disabled!");
    }

    public static SLPEngine getInstance() {
        return instance;
    }

    public static HytaleLogger getHytaleLogger() {
        return hytaleLogger;
    }
}
