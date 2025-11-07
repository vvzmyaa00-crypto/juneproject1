package basic.junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class DemoJunit {
	@Before
	public void setup() {
		System.out.println("Browser setup")	;
		System.out.println("Url setup")	;

}
	@Test
	public void titleverification() {
		System.out.println("Title Verification");
	}
@Test
public void ContentSearch() {
	System.out.println("Content Search");
	
}
@After
public void browserclose() {
	System.out.println("closing browser");
}
}