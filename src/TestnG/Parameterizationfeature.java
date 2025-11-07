package TestnG;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class Parameterizationfeature {
	@Parameters({"v"})
	@Test
	public void main(String vi) {
		System.out.println("value is:"+vi);
	}

}
