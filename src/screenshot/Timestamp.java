package screenshot;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Timestamp {
    public static void main(String[] args) {

        String timeStamp = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());
        System.out.println(timeStamp);
    }
}
