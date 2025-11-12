package classes;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class formatDataTime {

    private static LocalDateTime dateObj = LocalDateTime.now();

    public static String getFormatDate(){

        DateTimeFormatter formatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        String formattedObj = dateObj.format(formatObj);
        return formattedObj;
    }
}
