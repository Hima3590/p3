package pg3;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ResultTest {
	@Test
	public void testValidLogin() {
		Assert.assertEquals(Results.validate("admin","admin123"),"Login Successfull");
	}
	@Test
	public void testWrongPassword(){
		Assert.assertEquals(Results.validate("admin", "wrongpass"),"Login failed");
	}
	@Test
	public void testWrongUsername() {
		Assert.assertEquals(Results.validate("wronguser", "admin123"),"Login failed");
	}
	@Test
	public void testNullPassword() {
		Assert.assertEquals(Results.validate("admin", null),"Invalid input");
	}
	@Test
	public void testNullUsername() {
		Assert.assertEquals(Results.validate(null, "admin123"),"Invalid input");
	}
	

}
