import java.time.LocalDateTime;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SmartLogger implements Logger {
    private int counter = 0;

    public void log(String msg) {
        counter++;
        String heading;

        String message = msg.toLowerCase();
        Pattern pattern = Pattern.compile("\\berror\\b", Pattern.UNICODE_CHARACTER_CLASS);
        Matcher matcher = pattern.matcher(message);

        if (matcher.find()) {
            heading = "ERROR#";
        } else {
            heading = "INFO#";
        }

        System.out.println(heading + counter + " [" + LocalDateTime.now() + "] " + "<" + msg + ">");
    }
}
