package edu.ensias.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HadoopFileStatus {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.err.println("Usage: HadoopFileStatus <hdfs_dir> <current_name> <new_name>");
            System.exit(1);
        }
        String dir = args[0];
        String currentName = args[1];
        String newName = args[2];

        Configuration conf = new Configuration();
        FileSystem fs = null;
        try {
            fs = FileSystem.get(conf);
            Path filepath = new Path(dir, currentName);
            if (!fs.exists(filepath)) {
                System.out.println("File does not exist: " + filepath.toString());
                System.exit(1);
            }
            FileStatus status = fs.getFileStatus(filepath);

            System.out.println("File Name: " + filepath.getName());
            System.out.println("File Size: " + status.getLen() + " bytes");
            System.out.println("File owner: " + status.getOwner());
            System.out.println("File permission: " + status.getPermission());
            System.out.println("File Replication: " + status.getReplication());
            System.out.println("File Block Size: " + status.getBlockSize());

            BlockLocation[] blockLocations = fs.getFileBlockLocations(status, 0, status.getLen());
            for (BlockLocation blockLocation : blockLocations) {
                String[] hosts = blockLocation.getHosts();
                System.out.println("Block offset: " + blockLocation.getOffset());
                System.out.println("Block length: " + blockLocation.getLength());
                System.out.print("Block hosts: ");
                for (String host : hosts) {
                    System.out.print(host + " ");
                }
                System.out.println();
            }

            Path newPath = new Path(dir, newName);
            boolean renamed = fs.rename(filepath, newPath);
            System.out.println("Rename " + (renamed ? "successful" : "failed") + ": " + newPath.toString());

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (fs != null) try { fs.close(); } catch (IOException e) {}
        }
    }
}
