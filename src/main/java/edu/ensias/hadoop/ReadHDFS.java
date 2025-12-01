package edu.ensias.hadoop;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class ReadHDFS {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Usage: ReadHDFS <hdfs_path_to_file>");
            System.exit(1);
        }
        String pathStr = args[0];
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path path = new Path(pathStr);
        if (!fs.exists(path)) {
            System.err.println("File not found: " + pathStr);
            System.exit(1);
        }
        try (FSDataInputStream inStream = fs.open(path);
             BufferedReader br = new BufferedReader(new InputStreamReader(inStream))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } finally {
            fs.close();
        }
    }
}
