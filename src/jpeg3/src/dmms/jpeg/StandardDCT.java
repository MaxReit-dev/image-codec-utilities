package dmms.jpeg;

import dmms.jpeg.spec.*;

/**
 * Pattern implementation of interface DCTI. Uses the standard 2D DCT
 * algorithm.
 * @author Klaus Schoeffmann, Christian Spielvogel, Roland Tusch
 * @version 1.0
 */

public class StandardDCT implements DCTI {

    /**
     * Performs a forward DCT (also known as FDCT) on the given block of data.
     * @param the component block to transform into the frequency domain
     * @return a new data block containing the corresponding DCT coefficients
     *         for the given block. The returned block is not of type BlockI,
     *         sind the DCT coefficients are values of type double, not int.
     */
    public DCTBlockI forward(BlockI b) {
        int[][] blockData = b.getData();
        levelShift(blockData); 
	double[][] dctCoeffs = new double[b.N][b.N];

	/**
        * make your Implementation here
        **/

        System.err.println("DCT is missing in StandardDCT.java:30 ");
        System.exit(-1);	
	

        return new DCTBlock(dctCoeffs);
    }

    /**
     * Performs a level shift of the block samples to a signed representation.
     */
    protected void levelShift(int[][] blockData) {
	
	/**
	* make your Implementation here
	**/

    	System.err.println("levelShift is missing in StandardDCT.java:50 ");
	System.exit(-1);
    }
}
