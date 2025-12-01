/******************************************************************************
 *  Compilation:  javac BitmapCompressor.java
 *  Execution:    java BitmapCompressor - < input.bin   (compress)
 *  Execution:    java BitmapCompressor + < input.bin   (expand)
 *  Dependencies: BinaryIn.java BinaryOut.java
 *  Data files:   q32x48.bin
 *                q64x96.bin
 *                mystery.bin
 *
 *  Compress or expand binary input from standard input.
 *
 *  % java DumpBinary 0 < mystery.bin
 *  8000 bits
 *
 *  % java BitmapCompressor - < mystery.bin | java DumpBinary 0
 *  1240 bits
 ******************************************************************************/

/**
 *  The {@code BitmapCompressor} class provides static methods for compressing
 *  and expanding a binary bitmap input.
 *
 *  @author Robert Sedgewick
 *  @author Kevin Wayne
 *  @author Zach Blick
 *  @author YOUR NAME HERE
 */
public class BitmapCompressor {

    /**
     * Reads a sequence of bits from standard input, compresses them,
     * and writes the results to standard output.
     */
    public static void compress() {
        // Stores the starting number (0)
        boolean runNum = false;
        int currRun = 0;
        while (!BinaryStdIn.isEmpty()) {
            boolean currNum = BinaryStdIn.readBoolean();
            // If the run is still continuing or if it is over
            if (runNum == currNum) {
                currRun ++;
            }
            else {
                // Checks to see if it is over the limit to write out in 8 bits
                while (currRun > 255) {
                    BinaryStdOut.write(255,8);
                    BinaryStdOut.write(0,8);
                    currRun -= 255;
                }
                BinaryStdOut.write(currRun,8);
                currRun = 1;
                runNum = !runNum;
            }
        }
        // Writes the last run out
        while (currRun > 255) {
            BinaryStdOut.write(255,8);
            BinaryStdOut.write(0,8);
            currRun -= 255;
        }
        BinaryStdOut.write(currRun,8);
        BinaryStdOut.close();
    }

    /**
     * Reads a sequence of bits from standard input, decodes it,
     * and writes the results to standard output.
     */
    public static void expand() {
        boolean runNum = false;
        while (!BinaryStdIn.isEmpty()) {
            // Reads in the length of each run which is 8 bits
            // and writes out the corresponding boolean
            int len = BinaryStdIn.readInt(8);
            for (int i = 0; i < len; i++) {
                BinaryStdOut.write(runNum);
            }
            runNum = !runNum;
        }
        BinaryStdOut.close();
    }

    /**
     * When executed at the command-line, run {@code compress()} if the command-line
     * argument is "-" and {@code expand()} if it is "+".
     *
     * @param args the command-line arguments
     */
    public static void main(String[] args) {
        if      (args[0].equals("-")) compress();
        else if (args[0].equals("+")) expand();
        else throw new IllegalArgumentException("Illegal command line argument");
    }
}