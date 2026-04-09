package sit707_week4;

import org.junit.Assert;
import org.junit.Test;

/**
 * Tests functions in LoginForm.
 * @author Ahsan Habib
 */
public class LoginFormTest 
{

	@Test
	public void testStudentIdentity() {
		String studentId = "225138738";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Moksh Bansal";
		Assert.assertNotNull("Student name is null", studentName);
	}
	
	@Test
    public void testFailEmptyUsernameAndEmptyPasswordAndDontCareValCode()
    {
		LoginStatus status = LoginForm.login(null, null);
		Assert.assertTrue( status.isLoginSuccess() == false );
    }
	
	@Test
	public void testFailEmptyUsernameandWrongPasswordandDontCareValCode() {
		String name = null;
		String pswd = "xyz";
		LoginStatus status = LoginForm.login(name, pswd);
		Assert.assertTrue(status.isLoginSuccess() == false);
		Assert.assertEquals(status.getErrorMsg(), "Empty Username");
		System.out.println("[" + name + ", " + pswd + "] >> " + status);
	}
	
	@Test
	public void testFailWrongUsernameandWrongPasswordandDontCareValCode() {
		String name = "abc";
		String pswd = "xyz";
		LoginStatus status = LoginForm.login(name, pswd);
		Assert.assertTrue(status.isLoginSuccess() == false);
		Assert.assertEquals(status.getErrorMsg(), "Credential mismatch");
		System.out.println("[" + name + ", " + pswd + "] >> " + status);
	}
	
	@Test
	public void testFailCorrectUsernameandEmptyPasswordandDontCareValCode() {
		String name = "ahsan";
		String pswd = null;
		LoginStatus status = LoginForm.login(name, pswd);
		Assert.assertTrue(status.isLoginSuccess() == false);
		Assert.assertEquals(status.getErrorMsg(), "Empty Password");
		System.out.println("[" + name + ", " + pswd + "] >> " + status);
	}
	
	@Test
	public void testFailCorrectUsernameandWrongPasswordandDontCareValCode() {
		String name = "ahsan";
		String pswd = "xyz";
		LoginStatus status = LoginForm.login(name, pswd);
		Assert.assertTrue(status.isLoginSuccess() == false);
		Assert.assertEquals(status.getErrorMsg(), "Credential mismatch");
		System.out.println("[" + name + ", " + pswd + "] >> " + status);
	}
	
	@Test
	public void testFailEmptyUsernameandCorrectPasswordandDontCareValCode() {
		String name = null;
		String pswd = "ahsan_pass";
		LoginStatus status = LoginForm.login(name, pswd);
		Assert.assertTrue(status.isLoginSuccess() == false);
		Assert.assertEquals(status.getErrorMsg(), "Empty Username");
		System.out.println("[" + name + ", " + pswd + "] >> " + status);
	}
	
	@Test
	public void testFailWrongUsernameandCorrectPasswordandDontCareValCode() {
		String name = "abc";
		String pswd = "ahsan_pass";
		LoginStatus status = LoginForm.login(name, pswd);
		Assert.assertTrue(status.isLoginSuccess() == false);
		Assert.assertEquals(status.getErrorMsg(), "Credential mismatch");
		System.out.println("[" + name + ", " + pswd + "] >> " + status);
	}
	
	@Test
	public void testFailCorrectUsernameandCorrectPasswordandNullValCode() {
		String name = "ahsan";
		String pswd = "ahsan_pass";
		String valCode = null;
		LoginStatus status = LoginForm.login(name, pswd);
		Assert.assertTrue(status.isLoginSuccess());
		Assert.assertEquals(status.getErrorMsg(), "123456");
		System.out.println("[" + name + ", " + pswd + ", " + valCode +"] >> " + status);
		Assert.assertTrue(LoginForm.validateCode(valCode) == false);
		
	}
	
	@Test
	public void testFailCorrectUsernameandCorrectPasswordandWrongValCode() {
		String name = "ahsan";
		String pswd = "ahsan_pass";
		String valCode = "abcd";
		LoginStatus status = LoginForm.login(name, pswd);
		Assert.assertTrue(status.isLoginSuccess());
		Assert.assertEquals(status.getErrorMsg(), "123456");
		System.out.println("[" + name + ", " + pswd + ", " + valCode +"] >> " + status);
		Assert.assertTrue(LoginForm.validateCode(valCode) == false);
		
	}
	
	@Test
	public void testPassCorrectUsernameandCorrectPasswordandCorrectValCode() {
		String name = "ahsan";
		String pswd = "ahsan_pass";
		String valCode = "123456";
		LoginStatus status = LoginForm.login(name, pswd);
		Assert.assertTrue(status.isLoginSuccess());
		Assert.assertEquals(status.getErrorMsg(), "123456");
		System.out.println("[" + name + ", " + pswd + ", " + valCode +"] >> " + status);
		Assert.assertTrue(LoginForm.validateCode(valCode));
		
	}
	
	
}
