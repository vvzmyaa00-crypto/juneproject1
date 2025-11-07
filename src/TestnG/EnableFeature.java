package TestnG;

import org.testng.annotations.Test;

public class EnableFeature {

		@Test
		public void titleVerification() {
			System.out.println("Title Verification");
		}
		@Test
		public void pagesourceTextContains() {
			System.out.println("Text contains");
		}
		@Test(enabled = false)
		public void currentUrl() {
			System.out.println("Display current url");
		}
		@Test
		public void pagescreenshot() {
			System.out.println("screen shot");
		}
		@Test
		public void brokenLinks() {
			System.out.println("BrokenLinks");
		}
	}

