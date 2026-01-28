package slp.hytale.engine;

import java.time.Duration;

/**
 * -- Add Description --
 *
 * @version 1.0
 * @since 03.07.2021
 */
public class SLPUtils {

    public static String PREFIX_ARROW = "»";

    public static String convertToTime(int totalSeconds, boolean hour, boolean day) {
        String s;

        Duration duration = Duration.ofSeconds(totalSeconds);
        int days = Math.toIntExact(duration.toDaysPart());
        int hours = Math.toIntExact(duration.toHoursPart());
        int minutes = Math.toIntExact(duration.toMinutesPart());
        int seconds = Math.toIntExact(duration.toSecondsPart());

        String disDays = (days < 10 ? "0" : "") + days;
        String disHours = (hours < 10 ? "0" : "") + hours;
        String disMinu = (minutes < 10 ? "0" : "") + minutes;
        String disSec = (seconds < 10 ? "0" : "") + seconds;
        s = (day ? disDays + ":" : "") + (hour ? disHours + ":" : "") + disMinu + ":" + disSec;
        return s;
    }

    public static String convertSecondsToDHMS(int totalSeconds) {
        String s = "";
        Duration duration = Duration.ofSeconds(totalSeconds);

        int days = Math.toIntExact(duration.toDaysPart());
        int hours = Math.toIntExact(duration.toHoursPart());
        int minutes = Math.toIntExact(duration.toMinutesPart());
        int seconds = Math.toIntExact(duration.toSecondsPart());

        s = s + days + " Day" + (days != 1 ? "s" : "") + ", ";
        s = s + hours + " Hour" + (hours != 1 ? "s" : "") + ", ";
        s = s + minutes + " Minute" + (minutes != 1 ? "s" : "") + ", ";
        s = s + seconds + " Second" + (seconds != 1 ? "s" : "");

        return s;
    }

    public static String convertSecondsToHMS(int totalSeconds) {
        String s = "";
        Duration duration = Duration.ofSeconds(totalSeconds);

        int hours = Math.toIntExact(duration.toHoursPart());
        int minutes = Math.toIntExact(duration.toMinutesPart());
        int seconds = Math.toIntExact(duration.toSecondsPart());

        s = s + hours + " Hour" + (hours != 1 ? "s" : "") + ", ";
        s = s + minutes + " Minute" + (minutes != 1 ? "s" : "") + ", ";
        s = s + seconds + " Second" + (seconds != 1 ? "s" : "");

        return s;
    }

    public static String convertSecondsToMS(int totalSeconds) {
        String s = "";
        Duration duration = Duration.ofSeconds(totalSeconds);

        int minutes = Math.toIntExact(duration.toMinutesPart());
        int seconds = Math.toIntExact(duration.toSecondsPart());

        s = s + minutes + " Minute" + (minutes != 1 ? "s" : "") + ", ";
        s = s + seconds + " Second" + (seconds != 1 ? "s" : "");

        return s;
    }

}
