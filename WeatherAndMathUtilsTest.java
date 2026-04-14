package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class WeatherAndMathUtilsTest {
	
	@Test
	public void testStudentIdentity() {
		String studentId = "s223927982";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Ramneek Singh Bhangu";
		Assert.assertNotNull("Student name is null", studentName);
	}
	
	@Test
	public void testTrueNumberIsEven() {
		Assert.assertTrue(WeatherAndMathUtils.isEven(4));
	}

	@Test
	public void testFalseNumberIsEven() {
		Assert.assertFalse(WeatherAndMathUtils.isEven(5));
	}
	
	@Test
	public void testZeroIsEven() {
		Assert.assertTrue(WeatherAndMathUtils.isEven(0));
	}
	
	@Test
	public void testNegativeEvenNumberIsEven() {
		Assert.assertTrue(WeatherAndMathUtils.isEven(-8));
	}
	
	@Test
	public void testNegativeOddNumberIsNotEven() {
		Assert.assertFalse(WeatherAndMathUtils.isEven(-7));
	}
	
	@Test
	public void testCancelWeatherAdviceByWind() {
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(70.1, 0.0));
	}
	
	@Test
	public void testCancelWeatherAdviceByRain() {
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(0.0, 6.1));
	}
	
	@Test
	public void testCancelWeatherAdviceByCombinedConcerningWeather() {
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(46.0, 4.1));
	}
	
	@Test
	public void testWarnWeatherAdviceByWindOnly() {
		Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(46.0, 0.0));
	}
	
	@Test
	public void testWarnWeatherAdviceByRainOnly() {
		Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(0.0, 4.1));
	}
	
	@Test
	public void testAllClearWeatherAdvice() {
		Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(20.0, 1.0));
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void testWeatherAdviceNegativeWind() {
		WeatherAndMathUtils.weatherAdvice(-1.0, 1.0);
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void testWeatherAdviceNegativeRain() {
		WeatherAndMathUtils.weatherAdvice(1.0, -1.0);
	}
	
	@Test
	public void testPrimeForOne() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(1));
	}
	
	@Test
	public void testPrimeForThree() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(3));
	}
	
	@Test
	public void testPrimeForNine() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(9));
	}
}