package com.ontariotechu.sofe3980U;

import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.junit.runner.RunWith;

import org.junit.*;
import org.junit.runner.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.boot.test.context.*;
import org.springframework.boot.test.mock.mockito.*;
import org.springframework.test.context.junit4.*;

import static org.hamcrest.Matchers.containsString;
import static org.junit.Assert.*;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.BDDMockito.*;

@RunWith(SpringRunner.class)
@WebMvcTest(BinaryController.class)
public class BinaryControllerTest {

    @Autowired
    private MockMvc mvc;

   
    @Test
    public void getDefault() throws Exception {
        this.mvc.perform(get("/"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(view().name("calculator"))
			.andExpect(model().attribute("operand1", ""))
			.andExpect(model().attribute("operand1Focused", false));
    }
	
	    @Test
    public void getParameter() throws Exception {
        this.mvc.perform(get("/").param("operand1","111"))
            .andExpect(status().isOk())
            .andExpect(view().name("calculator"))
			.andExpect(model().attribute("operand1", "111"))
			.andExpect(model().attribute("operand1Focused", true));
    }
	@Test
	    public void postParameter() throws Exception {
        this.mvc.perform(post("/").param("operand1","111").param("operator","+").param("operand2","111"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(view().name("result"))
			.andExpect(model().attribute("result", "1110"))
			.andExpect(model().attribute("operand1", "111"));
    }
    @Test
    public void postInvalidOperator() throws Exception {
        this.mvc.perform(post("/").param("operand1","101").param("operator","-").param("operand2","1"))
            .andExpect(status().isOk())
            .andExpect(view().name("Error"));
    }

    @Test
    public void postEmptyOperandPlus() throws Exception {
        this.mvc.perform(post("/").param("operator","+").param("operand2","1"))
            .andExpect(status().isOk())
            .andExpect(view().name("result"))
            .andExpect(model().attribute("result", "1"))
            .andExpect(model().attribute("operand1", ""));
    }

    @Test
    public void postLeadingZerosPlus() throws Exception {
        this.mvc.perform(post("/").param("operand1","001").param("operator","+").param("operand2","001"))
            .andExpect(status().isOk())
            .andExpect(view().name("result"))
            .andExpect(model().attribute("result", "10"))
            .andExpect(model().attribute("operand1", "001"));
    }

    @Test
    public void postMissingOperator() throws Exception {
        this.mvc.perform(post("/").param("operand1","1").param("operand2","1"))
            .andExpect(status().isOk())
            .andExpect(view().name("Error"));
    }

        @Test
    public void normalConstructor()
    {
		Binary binary=new Binary("1001001");
        assertTrue( binary.getValue().equals("1001001"));
    }
    /**
     * Test The constructor with an invalid binary value of out-of-range digits
     */
    @Test
    public void constructorWithInvalidDigits()
    {
		Binary binary=new Binary("1001001211");
        assertTrue( binary.getValue().equals("0"));
    }
    /**
     * Test The constructor with an invalid binary value of alphabetic characters
     */
    @Test
    public void constructorWithInvalidChars()
    {
		Binary binary=new Binary("1001001A");
        assertTrue( binary.getValue().equals("0"));
    }
    /**
     * Test The constructor with an invalid binary value that has a sign
     */
    @Test
    public void constructorWithNegativeSign()
    {
		Binary binary=new Binary("-1001001");
        assertTrue( binary.getValue().equals("0"));
    }
    /**
     * T	est The constructor with a zero tailing valid binary value
     */
    @Test
    public void constructorWithZeroTailing()
    {
		Binary binary=new Binary("00001001");
        assertTrue( binary.getValue().equals("1001"));
    }
    /**
     * Test The constructor with an empty string
     */
    @Test
    public void constructorEmptyString()
    {
		Binary binary=new Binary("");
        assertTrue( binary.getValue().equals("0"));
    }
	/**
     * Test The add functions with two binary numbers of the same length
     */
    @Test
    public void add()
    {
		Binary binary1=new Binary("1000");
		Binary binary2=new Binary("1111");
		Binary binary3=Binary.add(binary1,binary2);
        assertTrue( binary3.getValue().equals("10111"));
    }
	/**
     * Test The add functions with two binary numbers, the length of the first argument is less than the second
     */
    @Test
    public void add2()
    {
		Binary binary1=new Binary("1010");
		Binary binary2=new Binary("11");
		Binary binary3=Binary.add(binary1,binary2);
        assertTrue( binary3.getValue().equals("1101"));
    }
	/**
     * Test The add functions with two binary numbers, the length of the first argument is greater than the second
     */
    @Test
    public void add3()
    {
		Binary binary1=new Binary("11");
		Binary binary2=new Binary("1010");
		Binary binary3=Binary.add(binary1,binary2);
        assertTrue( binary3.getValue().equals("1101"));
    }
	/**
     * Test The add functions with a binary numbers with zero
     */
    @Test
    public void add4()
    {
		Binary binary1=new Binary("0");
		Binary binary2=new Binary("1010");
		Binary binary3=Binary.add(binary1,binary2);
        assertTrue( binary3.getValue().equals("1010"));
    }
	/**
     * Test The add functions with two zeros
     */
    @Test
    public void add5()
    {
		Binary binary1=new Binary("0");
		Binary binary2=new Binary("0");
		Binary binary3=Binary.add(binary1,binary2);
        assertTrue( binary3.getValue().equals("0"));
    }

	/**
	 * Test The or function with two numbers of the same length
	 */
	@Test
	public void orSameLength()
	{
		Binary binary1 = new Binary("1001");
		Binary binary2 = new Binary("0110");
		Binary result = Binary.or(binary1, binary2);
		assertTrue(result.getValue().equals("1111"));
	}

	/**
	 * Test The or function where one operand is zero
	 */
	@Test
	public void orWithZero()
	{
		Binary binary1 = new Binary("0");
		Binary binary2 = new Binary("1010");
		Binary result = Binary.or(binary1, binary2);
		assertTrue(result.getValue().equals("1010"));
	}

	/**
	 * Test The or function with different lengths
	 */
	@Test
	public void orDifferentLengths()
	{
		Binary binary1 = new Binary("1");
		Binary binary2 = new Binary("0000");
		Binary result = Binary.or(binary1, binary2);
		assertTrue(result.getValue().equals("1"));
	}

	/**
	 * Test The and function with two numbers of the same length
	 */
	@Test
	public void andSameLength()
	{
		Binary binary1 = new Binary("1101");
		Binary binary2 = new Binary("1011");
		Binary result = Binary.and(binary1, binary2);
		assertTrue(result.getValue().equals("1001"));
	}

	/**
	 * Test The and function where one operand is zero
	 */
	@Test
	public void andWithZero()
	{
		Binary binary1 = new Binary("0");
		Binary binary2 = new Binary("1010");
		Binary result = Binary.and(binary1, binary2);
		assertTrue(result.getValue().equals("0"));
	}

	/**
	 * Test The and function with different lengths
	 */
	@Test
	public void andDifferentLengths()
	{
		Binary binary1 = new Binary("1");
		Binary binary2 = new Binary("1111");
		Binary result = Binary.and(binary1, binary2);
		assertTrue(result.getValue().equals("1"));
	}

	/**
	 * Test The multiply function with small numbers
	 */
	@Test
	public void multiplySmall()
	{
		Binary binary1 = new Binary("10"); // 2
		Binary binary2 = new Binary("11"); // 3
		Binary result = Binary.multiply(binary1, binary2); // 6 -> 110
		assertTrue(result.getValue().equals("110"));
	}

	/**
	 * Test The multiply function with zero
	 */
	@Test
	public void multiplyWithZero()
	{
		Binary binary1 = new Binary("0");
		Binary binary2 = new Binary("1010");
		Binary result = Binary.multiply(binary1, binary2);
		assertTrue(result.getValue().equals("0"));
	}

	/**
	 * Test The multiply function with larger numbers
	 */
	@Test
	public void multiplyLarger()
	{
		Binary binary1 = new Binary("101"); // 5
		Binary binary2 = new Binary("11");  // 3
		Binary result = Binary.multiply(binary1, binary2); // 15 -> 1111
		assertTrue(result.getValue().equals("1111"));
	}
}