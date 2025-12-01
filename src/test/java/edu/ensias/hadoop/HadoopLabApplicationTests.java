package edu.ensias.hadoop;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class HadoopLabApplicationTests {

    private final PrintStream originalOut = System.out;
    private final PrintStream originalErr = System.err;
    private ByteArrayOutputStream out;
    private ByteArrayOutputStream err;

    @BeforeEach
    void setUpStreams() {
        out = new ByteArrayOutputStream();
        err = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        System.setErr(new PrintStream(err));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
        System.setErr(originalErr);
    }

    @Test
    void testNoArgsShowsUsage() throws Exception {
        int code = HadoopLabApplication.run(new String[0]);
        String stdout = out.toString();
        assertTrue(stdout.contains("HadoopLabApplication - small wrapper"));
        assertEquals(1, code);
    }

    @Test
    void testUnknownCommand() throws Exception {
        int code = HadoopLabApplication.run(new String[] { "unknowncmd" });
        String stderr = err.toString();
        assertTrue(stderr.contains("Unknown command"));
        assertEquals(2, code);
    }

    @Test
    void testHelpCommand() throws Exception {
        int code = HadoopLabApplication.run(new String[] { "help" });
        String stdout = out.toString();
        assertTrue(stdout.contains("Usage:"));
        assertEquals(0, code);
    }
}
