package dmms.jpeg;

import dmms.jpeg.spec.*;
import java.awt.*;

/**
     * Performs downsampling of the chrominance components of the given YUV image.
     * In digital video and image processing, only the ratio's 4:2:2 and 4:2:0
     * denote meaningful sampling ratios (beside 4:4:4 of course), as components
     * are furthermore devided into blocks and minimum coded units for further
     * processing (see BlockGeneratorI).
     * @param yuvImg the YUV image to be downsampled
     * @param samplingRatio the ratio to use for downsampling chrominance information.
     *        Must be one of SubSamplerI.YUV_222 or SubSamplerI.YUV_420. SubSamplerI.YUV_444 is also possible
 	 *        but useless,
     *        since it only defines a ratio, where none of the components is downsampled.
     * @return a new YUV image, whose components Cb and Cr represent downsampled
     * components from those of the input image
     */

public class SubSampler implements SubSamplerI {

    public YUVImageI downSample(YUVImageI yuvImg, int samplingRatio) {
            switch (samplingRatio) {
                case YUV_444:   // nothing to downsample
                                return yuvImg;
                case YUV_422:   return downSample422(yuvImg);
                case YUV_420:   return downSample420(yuvImg);
                default:        throw new IllegalArgumentException("Invalid sampling ratio.");
            }
    }

    protected YUVImageI downSample422(YUVImageI yuvImg) {
        // downsample chrominance components
        ComponentI origCb = yuvImg.getComponent(yuvImg.Cb);
        ComponentI origCr = yuvImg.getComponent(yuvImg.Cr);
        int[][] origCbData = origCb.getData();
        int[][] origCrData = origCr.getData();
         // the sampled component is half of the width of its original one
        int[][] sampledCbData = new int[origCb.getSize().height][origCb.getSize().width/2];
        int[][] sampledCrData = new int[origCr.getSize().height][origCr.getSize().width/2];
		/**
		 * complete missing part !!!
		 **/
		 System.err.println("downSample422 missing");
		 System.exit(-1);
		 
		
        return new YUVImage((Component) yuvImg.getComponent(yuvImg.Y),
                            new Component(sampledCbData,yuvImg.Cb),
                            new Component(sampledCrData,yuvImg.Cr),
                            YUV_422);
    }

    protected YUVImageI downSample420(YUVImageI yuvImg) {
        // downsample chrominance components
        ComponentI origCb = yuvImg.getComponent(yuvImg.Cb);
        ComponentI origCr = yuvImg.getComponent(yuvImg.Cr);
        int[][] origCbData = origCb.getData();
        int[][] origCrData = origCr.getData();
         // the sampled component is half of the width and height of its original one
        int[][] sampledCbData = new int[origCb.getSize().height/2][origCb.getSize().width/2];
        int[][] sampledCrData = new int[origCr.getSize().height/2][origCr.getSize().width/2];
		
		/**
		 * complete missing part !!!
		 **/
		 System.err.println("downSample420 missing");
		 System.exit(-1);    
			
		
        return new YUVImage((Component) yuvImg.getComponent(yuvImg.Y),
                            new Component(sampledCbData,yuvImg.Cb),
                            new Component(sampledCrData,yuvImg.Cr),
                            YUV_420);
    }
}
