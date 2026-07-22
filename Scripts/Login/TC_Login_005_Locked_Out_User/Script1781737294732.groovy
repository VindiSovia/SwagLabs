import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable

/**
 * TC_Login_005 - Login dengan akun yang terkunci (locked_out_user)
 * 
 * Pre-condition  : Browser terbuka, aplikasi Swag Labs dapat diakses
 * Test Steps     :
 *   1. Navigasi ke URL aplikasi
 *   2. Input username locked_out_user dari env variable
 *   3. Input password valid dari env variable
 *   4. Klik tombol Login
 * Expected Result: Muncul pesan error "Sorry, this user has been locked out"
 */

WebUI.openBrowser('')
WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.BASE_URL)
WebUI.waitForElementVisible(findTestObject('Object Repository/Login Page/txt_Username'), 10)

// Input username yang terkunci dari env variable
WebUI.clearText(findTestObject('Object Repository/Login Page/txt_Username'))
WebUI.setText(findTestObject('Object Repository/Login Page/txt_Username'), GlobalVariable.LOCKED_USERNAME)
KeywordUtil.logInfo("Locked username diinput: ${GlobalVariable.LOCKED_USERNAME}")

// Input password valid dari env variable
WebUI.clearText(findTestObject('Object Repository/Login Page/txt_Password'))
WebUI.setText(findTestObject('Object Repository/Login Page/txt_Password'), GlobalVariable.PASSWORD)

WebUI.click(findTestObject('Object Repository/Login Page/btn_Login'))

// Verifikasi: Pesan error locked out muncul
WebUI.waitForElementVisible(findTestObject('Object Repository/Login Page/lbl_ErrorMessage'), 10)
String errorMessage = WebUI.getText(findTestObject('Object Repository/Login Page/lbl_ErrorMessage'))
WebUI.verifyMatch(errorMessage, '.*Sorry, this user has been locked out.*', true)
KeywordUtil.markPassed("TC_Login_005 PASSED: Error locked out user - ${errorMessage}")

WebUI.closeBrowser()
