package edu.ensias.hadoop;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.BufferedWriter;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class WriteHDFS {
    public static void main(String[] args) throws IOException {
        if (args.length < 2) {
            System.err.println("Usage: WriteHDFS <hdfs_path_to_create> <text_to_write>");
            System.exit(1);
        }
        String target = args[0];
        String text = args[1];

        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path path = new Path(target);

        if (!fs.exists(path)) {
            try (FSDataOutputStream out = fs.create(path);
                 BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(out, "UTF-8"))) {
                bw.write(text);
                bw.newLine();
            }
            System.out.println("File created: " + target);
        } else {
            System.out.println("File already exists: " + target);
        }
        fs.close();
    }
}
