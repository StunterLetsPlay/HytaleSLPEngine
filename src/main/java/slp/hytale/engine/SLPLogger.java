package slp.hytale.engine;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import slp.hytale.engine.color.HexColor;

import java.util.ArrayList;
import java.util.Collections;

/**
 * @version 1.0
 * @since 08.07.2021
 */
public class SLPLogger {

    private ArrayList<PlayerRef> targets;

    private Message prefix;
    private String msg;

    public static SLPLogger createLog(Message prefix, String msg) {
        SLPLogger logger = new SLPLogger();
        logger.setPrefix(prefix);
        logger.setMsg(msg);
        return logger;
    }

    private void setPrefix(Message prefix) {
        this.prefix = prefix;
    }

    private void setMsg(String msg) {
        this.msg = msg;
    }

    public SLPLogger setPlayers(ArrayList<PlayerRef> list) {
        targets = list;
        return this;
    }

    public SLPLogger setPlayer(PlayerRef target) {
        targets = new ArrayList<>(Collections.singleton(target));
        return this;
    }

    private void checkPlayers() {
        if (targets == null)
            targets = new ArrayList<>(Universe.get().getPlayers());
    }

    public void logError() {
        checkPlayers();

        Message message = Message.raw("ERROR!").color(HexColor.UNIFORM_DARK_RED).bold(true)
                .insert(Message.raw("\n"))
                .insert(prefix).insert(Message.raw(msg).color(HexColor.UNIFORM_RED));
        HytaleLogger.getLogger().atSevere().log(msg);
        targets.forEach(p -> {
            p.sendMessage(message);
        });
    }

    public void logWarning() {
        checkPlayers();
        Message message = Message.raw("WARNING").bold(true).color(HexColor.UNIFORM_ORANGE)
                .insert(Message.raw("\n"))
                .insert(prefix).insert(Message.raw(msg).color(HexColor.UNIFORM_YELLOW));
        HytaleLogger.getLogger().atWarning().log(msg);
        targets.forEach(p -> {
            p.sendMessage(message);
        });
    }

    public void logDebug() {
        checkPlayers();
        Message message = Message.raw("DEBUG").bold(true).color(HexColor.UNIFORM_BLUE)
                .insert(Message.raw("\n"))
                .insert(prefix).insert(Message.raw(msg).color(HexColor.UNIFORM_TURQOISE));
        HytaleLogger.getLogger().atInfo().log(msg);
        targets.forEach(p -> {
            p.sendMessage(message);
        });
    }

}
