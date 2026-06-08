/* 1. Find and return true or false if String contains orderUUID


app=edi_adapter_converter wingtipsTrace=8faeae6709355291 INFO  OrderCreateClient - action=EDIOrderSent originalFilename=Integration_test_Contract customerName=0005084863 orderUUID=d34149d8-88ab-4791-bb0a-46c96e034200 poNum=Test_TS5155079515 lineCount=3

2. Find and return orderUUID substring from string


app=edi_adapter_converter wingtipsTrace=8faeae6709355291 INFO  OrderCreateClient - action=EDIOrderSent originalFilename=Integration_test_Contract customerName=0005084863 orderUUID=d34149d8-88ab-4791-bb0a-46c96e034200 poNum=Test_TS5155079515 lineCount=3


3. Find and return user email from string


test 2667843 (test_email@griddynamics.com) test 67483 some string


4. find and return how many orders were created from this string -


app=edi_adapter_splitter wingtipsTrace=225debfbe6e5fac7 poiFileName=Integration_test_Contract INFO  LogUtils - POI file name: [Integration_test_Contract], total number of orders successfully processed: [2]
*/
package Part2;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task3 {

    static String log = "app=edi_adapter_converter wingtipsTrace=8faeae6709355291 INFO  OrderCreateClient" +
            " - action=EDIOrderSent originalFilename=Integration_test_Contract customerName=0005084863" +
            " orderUUID=d34149d8-88ab-4791-bb0a-46c96e034200 poNum=Test_TS5155079515 lineCount=3";

    static String emailString = "test 2667843 (test_email@griddynamics.com) test 67483 some string";

    static String ordersLog = "app=edi_adapter_splitter wingtipsTrace=225debfbe6e5fac7" +
            " poiFileName=Integration_test_Contract INFO  LogUtils - POI file name:" +
            " [Integration_test_Contract], total number of orders successfully processed: [2]";

    public static boolean containsOrderUUID(String input) {
        Pattern pattern = Pattern.compile("orderUUID");
        Matcher matcher = pattern.matcher(input);
        return matcher.find();
    }

    public static String extractOrderUUID(String input) {
        Pattern pattern = Pattern.compile("orderUUID=([\\w-]+)");
        Matcher matcher = pattern.matcher(input);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    public static String extractEmail(String input) {
        Pattern pattern = Pattern.compile("([\\w._-]+@[\\w.-]+\\.[a-zA-Z]{2,})");
        Matcher matcher = pattern.matcher(input);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    public static int extractOrderCount(String input) {
        Pattern pattern = Pattern.compile("processed: \\[(\\d+)\\]");
        Matcher matcher = pattern.matcher(input);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        return 0;
    }

    public static void main(String[] args) {

        System.out.println("TASK 1");
        System.out.println("Contains orderUUID: " + containsOrderUUID(log));

        System.out.println("\nTASK 2");
        System.out.println("orderUUID value: " + extractOrderUUID(log));

        System.out.println("\nTASK 3");
        System.out.println("Email: " + extractEmail(emailString));

        System.out.println("\nTASK 4");
        System.out.println("Orders created: " + extractOrderCount(ordersLog));
    }
}