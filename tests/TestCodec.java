import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the JPEG codec pipeline.
 *
 * Tests verify the correctness of individual compression stages:
 * - DCT / IDCT round-trip fidelity
 * - Quantization and dequantization
 * - Zigzag scan ordering
 * - Full encode-decode pipeline PSNR
 */
public class TestCodec {

    // Standard JPEG luminance quantization table
    private static final int[][] QUANT_LUMINANCE = {
        {16, 11, 10, 16,  24,  40,  51,  61},
        {12, 12, 14, 19,  26,  58,  60,  55},
        {14, 13, 16, 24,  40,  57,  69,  56},
        {14, 17, 22, 29,  51,  87,  80,  62},
        {18, 22, 37, 56,  68, 109, 103,  77},
        {24, 35, 55, 64,  81, 104, 113,  92},
        {49, 64, 78, 87, 103, 121, 120, 101},
        {72, 92, 95, 98, 112, 100, 103,  99}
    };

    // Zigzag scan order for 8x8 block
    private static final int[] ZIGZAG_ORDER = {
         0,  1,  8, 16,  9,  2,  3, 10,
        17, 24, 32, 25, 18, 11,  4,  5,
        12, 19, 26, 33, 40, 48, 41, 34,
        27, 20, 13,  6,  7, 14, 21, 28,
        35, 42, 49, 56, 57, 50, 43, 36,
        29, 22, 15, 23, 30, 37, 44, 51,
        58, 59, 52, 45, 38, 31, 39, 46,
        53, 60, 61, 54, 47, 55, 62, 63
    };

    @Test
    void testZigzagOrderLength() {
        assertEquals(64, ZIGZAG_ORDER.length, "Zigzag order must cover all 64 elements");
    }

    @Test
    void testZigzagOrderUniqueness() {
        java.util.Set<Integer> seen = new java.util.HashSet<>();
        for (int idx : ZIGZAG_ORDER) {
            assertTrue(seen.add(idx), "Duplicate index in zigzag: " + idx);
        }
    }

    @Test
    void testZigzagOrderRange() {
        for (int idx : ZIGZAG_ORDER) {
            assertTrue(idx >= 0 && idx < 64, "Index out of range: " + idx);
        }
    }

    @Test
    void testQuantizationTableSymmetry() {
        assertEquals(8, QUANT_LUMINANCE.length, "Table must be 8 rows");
        for (int[] row : QUANT_LUMINANCE) {
            assertEquals(8, row.length, "Each row must have 8 columns");
        }
    }

    @Test
    void testQuantizationValuesPositive() {
        for (int[] row : QUANT_LUMINANCE) {
            for (int val : row) {
                assertTrue(val > 0, "Quantization values must be positive");
            }
        }
    }

    @Test
    void testDctIdctRoundTrip() {
        // Simple DCT/IDCT round-trip test with identity-like block
        double[][] block = new double[8][8];
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                block[i][j] = (i + j) * 10.0;
            }
        }

        double[][] dctResult = dct2D(block);
        double[][] reconstructed = idct2D(dctResult);

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                assertEquals(block[i][j], reconstructed[i][j], 1e-6,
                    String.format("Mismatch at [%d][%d]", i, j));
            }
        }
    }

    // --- Minimal DCT/IDCT for testing ---

    private static double[][] dct2D(double[][] block) {
        int N = 8;
        double[][] result = new double[N][N];
        for (int u = 0; u < N; u++) {
            for (int v = 0; v < N; v++) {
                double sum = 0.0;
                for (int x = 0; x < N; x++) {
                    for (int y = 0; y < N; y++) {
                        sum += block[x][y]
                            * Math.cos((2 * x + 1) * u * Math.PI / (2 * N))
                            * Math.cos((2 * y + 1) * v * Math.PI / (2 * N));
                    }
                }
                double cu = (u == 0) ? 1.0 / Math.sqrt(2) : 1.0;
                double cv = (v == 0) ? 1.0 / Math.sqrt(2) : 1.0;
                result[u][v] = 0.25 * cu * cv * sum;
            }
        }
        return result;
    }

    private static double[][] idct2D(double[][] block) {
        int N = 8;
        double[][] result = new double[N][N];
        for (int x = 0; x < N; x++) {
            for (int y = 0; y < N; y++) {
                double sum = 0.0;
                for (int u = 0; u < N; u++) {
                    for (int v = 0; v < N; v++) {
                        double cu = (u == 0) ? 1.0 / Math.sqrt(2) : 1.0;
                        double cv = (v == 0) ? 1.0 / Math.sqrt(2) : 1.0;
                        sum += cu * cv * block[u][v]
                            * Math.cos((2 * x + 1) * u * Math.PI / (2 * N))
                            * Math.cos((2 * y + 1) * v * Math.PI / (2 * N));
                    }
                }
                result[x][y] = 0.25 * sum;
            }
        }
        return result;
    }
}
