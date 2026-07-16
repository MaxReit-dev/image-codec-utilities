package dmms.jpeg;

import dmms.jpeg.spec.*;
import java.awt.*;
import java.awt.image.*;

/**
 * Pattern implementation of interface ColorSpaceConverterI.
 * @author Klaus Schoeffmann, Roland Tusch
 * @version 1.0
 */

public class ColorSpaceConverter implements ColorSpaceConverterI {

    
	/**
     * Converts the given image in RGB color space to an equivalent image
     * in the YUV color space. The YUV image is represented by its components
     * Y, Cb and Cr.
     * @param rgbImg the RGB image to be converted
     * @return the equivalent image in YUV color space, or null, if there
     *         was a problem in reading the pixel values of the given image
     */
	
    public YUVImageI convertRGBToYUV( int[][] redData, int[][] greenData, int[][] blueData, int samplingRatio  ){
		int imgWidth = redData[0].length;
		int imgHeight = redData.length;

		int[][] Y = new int[imgHeight][imgWidth];
        int[][] Cb = new int[imgHeight][imgWidth];
        int[][] Cr = new int[imgHeight][imgWidth];
		
		
		/*
		 ** IMPLEMENT color conversion part here !!!!
		 **/
		System.err.println("ColorSpaceConverter missing");
		System.exit(-1);
		
		
        return new YUVImage(new Component(Y,YUVImageI.Y),
                            new Component(Cb,YUVImageI.Cb),
                            new Component(Cr,YUVImageI.Cr),
                            samplingRatio);
	}//convertRGBToYUV
}
