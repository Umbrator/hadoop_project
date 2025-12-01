package edu.ensias.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HadoopFileStatusNonExit {

    public static void mainRename(String dir, String currentName, String newName) {
        Configuration conf = new Configuration();

        try (FileSystem fs = FileSystem.get(conf)) {

            Path filepath = new Path(dir, currentName);

            if (!fs.exists(filepath)) {
                System.out.println("File does not exist: " + filepath.toString());
                return;
            }

            FileStatus status = fs.getFileStatus(filepath);

            System.out.println("File Name: " + filepath.getName());
            System.out.println("File Size: " + status.getLen() + " bytes");
            System.out.println("File Owner: " + status.getOwner());
            System.out.println("File Permission: " + status.getPermission());
            System.out.println("File Replication: " + status.getReplication());
            System.out.println("File Block Size: " + status.getBlockSize());

            BlockLocation[] blockLocations = fs.getFileBlockLocations(status, 0, status.getLen());
            for (BlockLocation bl : blockLocations) {
                System.out.println("Block Offset: " + bl.getOffset());
                System.out.println("Block Length: " + bl.getLength());
                System.out.print("Block Hosts: ");
                for (String h : bl.getHosts())
                    System.out.print(h + " ");
                System.out.println();
            }

            Path newPath = new Path(dir, newName);
            boolean renamed = fs.rename(filepath, newPath);
            System.out.println("Renamed: " + renamed);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
