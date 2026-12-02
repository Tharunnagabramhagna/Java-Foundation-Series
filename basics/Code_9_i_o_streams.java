import java.io.*;
import java.util.*;

// InputStream is an abstract class in the java.io package used for reading byte-oriented data.

public class Code_9_i_o_streams {
    public static void main(String[] args) throws IOException {
        System.out.println("\n--InputStream--\n");
        byte[] data = {65, 66, 67, 68};

        ByteArrayInputStream in = new ByteArrayInputStream(data);
        int value;

        // value = in.read() => value reads the values in data
        System.out.println("Data array Output : ");
        while((value = in.read()) != -1)
            System.out.print((char)value); // convert number to char

        in.close();
    }
}
