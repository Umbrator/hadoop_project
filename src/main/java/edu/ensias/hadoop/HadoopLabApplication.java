package edu.ensias.hadoop;

import java.io.IOException;

/**
 * Simple CLI wrapper to call the three utilities:
 *  - HadoopFileStatus <hdfs_dir> <current_name> <new_name>
 *  - ReadHDFS <hdfs_path_to_file>
 *  - WriteHDFS <hdfs_path_to_create> <text_to_write>
 *
 * Usage examples:
 *  java -cp yourjar edu.ensias.hadoop.HadoopLabApplication status /user/root/input purchases.txt achats.txt
 *  java -cp yourjar edu.ensias.hadoop.HadoopLabApplication read /input/achats.txt
 *  java -cp yourjar edu.ensias.hadoop.HadoopLabApplication write /input/bonjour.txt "Bonjour!"
 *
 * This wrapper avoids calling System.exit so it is test-friendly.
 */
public class HadoopLabApplication {

    public static void main(String[] args) {
        try {
            int code = run(args);
            if (code != 0) {
                System.err.println("Finished with code: " + code);
            }
        } catch (Throwable t) {
            t.printStackTrace();
        }
    }

    /**
     * Run the CLI. Returns 0 on success, non-zero on usage or error.
     */
    public static int run(String[] args) throws IOException {
        if (args == null || args.length == 0) {
            printUsage();
            return 1;
        }

        String cmd = args[0].toLowerCase();
        switch (cmd) {
            case "status":
            case "filestatus":
                // expected args: status <hdfs_dir> <current_name> <new_name>
                if (args.length != 4) {
                    System.err.println("Usage: status <hdfs_dir> <current_name> <new_name>");
                    return 2;
                }
                HadoopFileStatusMain.call(args[1], args[2], args[3]);
                return 0;

            case "read":
                // expected args: read <hdfs_path_to_file>
                if (args.length != 2) {
                    System.err.println("Usage: read <hdfs_path_to_file>");
                    return 2;
                }
                ReadHDFSMain.call(args[1]);
                return 0;

            case "write":
                // expected args: write <hdfs_path_to_create> <text_to_write>
                if (args.length != 3) {
                    System.err.println("Usage: write <hdfs_path_to_create> <text_to_write>");
                    return 2;
                }
                WriteHDFSMain.call(args[1], args[2]);
                return 0;

            case "help":
            case "-h":
            case "--help":
                printUsage();
                return 0;

            default:
                System.err.println("Unknown command: " + cmd);
                printUsage();
                return 2;
        }
    }

    private static void printUsage() {
        System.out.println("HadoopLabApplication - small wrapper to test HDFS utilities");
        System.out.println("Usage:");
        System.out.println("  status <hdfs_dir> <current_name> <new_name>    : show info and rename file");
        System.out.println("  read <hdfs_path_to_file>                       : print file contents");
        System.out.println("  write <hdfs_path_to_create> <text_to_write>    : create a file with given text");
        System.out.println("Examples:");
        System.out.println("  status /user/root/input purchases.txt achats.txt");
        System.out.println("  read /input/achats.txt");
        System.out.println("  write /input/bonjour.txt \"Bonjour tout le monde!\"");
    }

    //
    // Helper small adapters that call the existing utility logic without System.exit
    // (Assumes you created small wrapper call methods in your original classes;
    // if not, we adapt by moving logic from main into static call methods.)
    //

    // Adapter for HadoopFileStatus
    static class HadoopFileStatusMain {
        public static void call(String dir, String currentName, String newName) {
            // reuse the HadoopFileStatus logic but avoid System.exit
            HadoopFileStatusNonExit.mainRename(dir, currentName, newName);
        }
    }

    // Adapter for ReadHDFS
    static class ReadHDFSMain {
        public static void call(String path) throws IOException {
            ReadHDFSNonExit.mainRead(path);
        }
    }

    // Adapter for WriteHDFS
    static class WriteHDFSMain {
        public static void call(String path, String text) throws IOException {
            WriteHDFSNonExit.mainWrite(path, text);
        }
    }
}
