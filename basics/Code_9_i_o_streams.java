import java.io.*;
import java.util.*;

// InputStream is an abstract class in the java.io package used for reading byte-oriented data.

// OutputStream is an abstract class in the java.io package used for writing byte-oriented data to a destination.

public class Code_9_i_o_streams {
    public static void main(String[] args) throws IOException {
        System.out.println("\n--InputStream--\n");
        byte[] data = { 65, 66, 67, 68 };

        InputStream in = new ByteArrayInputStream(data);
        int value;

        // value = in.read() => value reads the values in data
        System.out.print("Data array Output : ");
        while ((value = in.read()) != -1)
            System.out.print((char) value); // convert number to char

        in.close();

        System.out.println("\n\n--OutputStreams--\n");
        OutputStream out = new ByteArrayOutputStream();

        String text = "Hello Java";

        byte[] data1 = text.getBytes(); // string --> bytes (for input)

        out.write(data1); // write it to out stream

        System.out.println("Output Text : " + out.toString()); // convert the bytes to string to display

        out.close();

        System.out.println("\n--FileInputStream--\n");

        // try-with-resources process
        // pass the data.txt file as argument to stream obj directly
        try (FileInputStream f1 = new FileInputStream("data.txt")) {
            int val;

            while ((val = f1.read()) != -1)
                System.out.print((char) val);

            f1.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // By default this can overwrite or write a content in a txt file
        System.out.println("\n--FileOutputStreams--\n");

        try (FileOutputStream fout = new FileOutputStream("data1.txt")) {
            String para = "I am Here to collect you Mr.Banner";

            fout.write(para.getBytes());
            fout.close();

            System.out.println("The text is written in data.txt\n");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // Copying a File with Byte Streams
        System.out.println("\n--Copying a Byte Stream File--\n");

        FileInputStream fin = new FileInputStream("input.jpg");
        FileOutputStream fou = new FileOutputStream("copy.jpg");

        byte[] buffer = new byte[1024];
        int n;

        while ((n = in.read(buffer)) != -1)
            out.write(buffer, 0, n); // (buffer, value, len)

        fin.close();
        fou.close();

        System.out.println("Copied Successfully!");

        // Append Mode Using FileOutputStream
        System.out.println("\n--Append Mode Using FileOutputStream--\n");
        String newLog = "\nUser Logged in at 10:20PM";

        try (FileOutputStream fos = new FileOutputStream("log.txt", true)) {
            fos.write(newLog.getBytes());
            System.out.println("Appended log.txt successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Append Mode Using FileWriter
        System.out.println("\n--Append Mode Using FileWriter--\n");
        try (FileWriter fw = new FileWriter("data.txt", true)) {
            fw.write("\nHell Answers to me, For I am Doom!");
            System.out.println("Appended data.txt successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // FileReader
        System.out.println("\n--FileReader--\n");
        try (FileReader fr = new FileReader("data.txt")) {
            int ch;
            while ((ch = fr.read()) != -1)
                System.out.print((char) ch);
            System.out.println("\nReaded data.txt file\n");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // BufferedOutputStream
        System.out.println("\n--BufferedOutputStream--\n");
        String str = "Let's Get Started.";
        try(BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("data2.txt"))) {
            bos.write(str.getBytes());
            System.out.println("Written data in data2.txt successfully!");
        } catch(IOException e) {
            e.printStackTrace();
        }

        // BufferedInputStram
        try(BufferedInputStream bis = new BufferedInputStream(new FileInputStream("data2.txt"))) {
            int ch;
            while((ch = bis.read()) != -1)
                System.out.print((char)ch);
            System.out.println("\nDisplayed the Data of data2.txt successfully.");
        } catch(IOException e) {
            e.printStackTrace();
        }

        // BufferedWriter
        System.out.println("\n--BufferedWriter--\n");
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("simple_logs.txt"))) {
            bw.write("INFO : Application Started!");
            bw.newLine();
            bw.write("WARN : Memeory uasge at 80%");
            bw.newLine();
            bw.write("ERROR: Database connectivity error");
            bw.newLine();
            System.out.println("Written Data in simple_logs.txt successfully.\n");
        } catch(IOException e) {
            e.printStackTrace();
        }
        
        // BufferedReader
        System.out.println("\n--BufferedReader\n");
        try(BufferedReader bo = new BufferedReader(new FileReader("simple_logs.txt"))) {
            String line;
            int lineNo = 1;

            while((line = bo.readLine()) != null) {
                System.out.println("Line "+lineNo+" -> "+line);
                lineNo++;
            }
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}
