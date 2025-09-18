/**
 * 
 */
package First;

/**
 * 
 */
public class Problem1 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// Given diameters (in miles)
        double earthDiameterMiles = 7600.0;
        double sunDiameterMiles = 865000.0;

        // Compute radius
        double earthHalfSpan = earthDiameterMiles / 2.0;
        double sunHalfSpan = sunDiameterMiles / 2.0;

        // Volume formula for a sphere: (4/3) * π * r³
        double earthCubicMiles = (4.0 / 3.0) * Math.PI * Math.pow(earthHalfSpan, 3);
        double sunCubicMiles = (4.0 / 3.0) * Math.PI * Math.pow(sunHalfSpan, 3);

        // Sun-to-Earth volume ratio
        double sunToEarthRatio = sunCubicMiles / earthCubicMiles;

        // Display results
        System.out.println("The volume of the Earth is " + String.format("%,.0f", earthCubicMiles) + " cubic miles, the volume of the sun is " + String.format("%,.0f", sunCubicMiles) + " cubic miles, and the ratio of the volume of the Sun to the volume of the Earth is "+ String.format("%,.0f", sunToEarthRatio) + ".");

	}

}
