package batch;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class groupTest {
	@Test
	public void flipkart() {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
	}
	@Test
	public void amazon() {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=8259954552309822393&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9062111&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
	}
	@Test
	public void myntra() {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.myntra.com/?af_xp=custom&af_force_deeplink=true&af_pmod_priority=equal&pid=fayma3rg_int&is_retargeting=true&af_click_lookback=1d&utm_source=gh_faym&utm_medium=Faym_rev&utm_campaign=gh_faym$ayushp_faym$cf45d$cf45d$6895b23de9a63e3bed359a5b$$1754640994078&af_reengagement_window=14d&af_siteid=gh_faym&sub1=gh_faym$ayushp_faym$cf45d$cf45d$6895b23de9a63e3bed359a5b$$1754640994078&sub2=gh_faym$ayushp_faym$cf45d$cf45d$6895b23de9a63e3bed359a5b$$1754640994078&c=gh_faym$ayushp_faym$cf45d$cf45d$6895b23de9a63e3bed359a5b$$1754640994078&gad_source=1&gad_campaignid=22898810348&gbraid=0AAAABA8fKxoNbSzmTlSGzJipajOGERQSi&gclid=Cj0KCQjw_L_FBhDmARIsAItqgt7GIBZmhagLeID2wu4B9AvcJT7D_PyszcmJVnvJc3BvRIZRrShduWwaAgq1EALw_wcB");
	}
	@Test
	public void zomato() {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.zomato.com/pune");
	}
	@Test
	public void swiggy() {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.swiggy.com/restaurants");
	}

}
