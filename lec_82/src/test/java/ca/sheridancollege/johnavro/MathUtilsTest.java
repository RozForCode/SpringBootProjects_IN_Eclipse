package ca.sheridancollege.johnavro;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertAll;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MathUtilsTest {

	private MathUtils mathUtils;
	
	@BeforeEach
	void InitEach() {
		mathUtils = new MathUtils();
	}
	// do this in nested class 
	@Test
	public void addPositive() {
		assertEquals(4, MathUtils.addPositive(2,2),"Numbers provided should be positive and method should return the sum");
	}
	
	@Test
	public void addNegative() {
		assertEquals(-4, MathUtils.addNegative(-2,-2),"Numbers provided should be negative and method should return the sum");
	}
	
	@Test
	public void addNegativePostive() {
		assertEquals(0, MathUtils.addNegativePostive(-2,2),"First Positive Second Negative and method should return the sum");
	}
	@Test 
	public void multiply() {
		assertEquals(20, MathUtils.multiply(10,2),"Should return product");
	}
	@Test 
	public void substract() {
		assertEquals(0, MathUtils.substract(10,10),"Should return the difference");
	}
	@Test 
	public void divide() {
		assertEquals(1, MathUtils.divide(10,10),"Should return the difference");
	}
	
	@Test
	void testDivide() {
		assertThrows(ArithmeticException.class, ()-> mathUtils.divide2(2,0), "No division by 0");
	}
	@Test 
	void testMultiply() {
		assertAll(
				()-> assertEquals(0,MathUtils.multiply(2,0),"No NO"),
				()-> assertEquals(4,MathUtils.multiply(2,2),"No NO"),
				()-> assertEquals(4,MathUtils.multiply(-2,-2),"No NO"),
				()-> assertEquals(-4,MathUtils.multiply(-2,2),"No NO")
				);
	}
}
