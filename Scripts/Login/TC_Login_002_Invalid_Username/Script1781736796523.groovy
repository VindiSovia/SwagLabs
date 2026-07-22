import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable

/**
 * TC_Login_002 - Login dengan username yang tidak valid
 *
 * Pre-condition  : Browser terbuka, aplikasi Swag Labs dapat diakses
 * Test Steps     :
 *   1. Navigasi ke URL aplikasi
 *   2. Input username tidak valid
 *   3. Input password valid dari env variable
 *   4. Klik tombol Login
 * Expected Result: Muncul pesan error "Username and password do not match any user..."
 */

WebUI.openBrowser('')
WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.BASE_URL)
WebUI.waitForElementVisible(findTestObject('Object Repository/Login Page/txt_Username'), 10)

// Input username tidak valid
WebUI.clearText(findTestObject('Object Repository/Login Page/txt_Username'))
WebUI.setText(findTestObject('Object Repository/Login Page/txt_Username'), 'invalid_user')
KeywordUtil.logInfo("Username tidak valid diinput: invalid_user")

// Input password valid dari env
WebUI.clearText(findTestObject('Object Repository/Login Page/txt_Password'))
WebUI.setText(findTestObject('Object Repository/Login Page/txt_Password'), GlobalVariable.PASSWORD)

WebUI.click(findTestObject('Object Repository/Login Page/btn_Login'))

// Verifikasi: Pesan error muncul
WebUI.waitForElementVisible(findTestObject('Object Repository/Login Page/lbl_ErrorMessage'), 10)
WebUI.verifyElementVisible(findTestObject('Object Repository/Login Page/lbl_ErrorMessage'))

String errorMessage = WebUI.getText(findTestObject('Object Repository/Login Page/lbl_ErrorMessage'))
WebUI.verifyMatch(errorMessage,
	'.*Username and password do not match any user in this service.*',
	true)
KeywordUtil.markPassed("TC_Login_002 PASSED: Error message tampil untuk username tidak valid - ${errorMessage}")

// Verifikasi tetap di halaman login
WebUI.verifyElementVisible(findTestObject('Object Repository/Login Page/btn_Login'))

WebUI.closeBrowser()
