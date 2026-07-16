package dmms.jpeg.spec;

import java.awt.*;


public interface PPMReaderI{
	
	/**
	* This method produces 3 two-dimensional arrays,
	* containing the RGB data from the file pointed to by
	* @fileLocation PPM file
	* @return 1st dim: red pixels, 2nd dim: green pixels, 3rd dim: blue pixels
	**/
	public int[][][] readImage( String fileLocation );
	
}//PPMReader


	
	
	
	
	
	
	
	
	
