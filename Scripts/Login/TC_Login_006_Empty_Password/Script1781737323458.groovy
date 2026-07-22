import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable

/**
 * TC_Login_006 - Login dengan password kosong (username diisi)
 * 
 * Pre-condition  : Browser terbuka, aplikasi Swag Labs dapat diakses
 * Test Steps     :
 *   1. Navigasi ke URL aplikasi
 *   2. Input username valid dari env variable
 *   3. Tidak input password (kosong)
 *   4. Klik tombol Login
 * Expected Result: Muncul pesan error "Password is required"
 */

WebUI.openBrowser('')
WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.BASE_URL)
WebUI.waitForElementVisible(findTestObject('Object Repository/Login Page/txt_Username'), 10)

// Input username valid, password dikosongkan
WebUI.clearText(findTestObject('Object Repository/Login Page/txt_Username'))
WebUI.setText(findTestObject('Object Repository/Login Page/txt_Username'), GlobalVariable.USERNAME)
KeywordUtil.logInfo("Username diinput: ${GlobalVariable.USERNAME}")

WebUI.clearText(findTestObject('Object Repository/Login Page/txt_Password'))
KeywordUtil.logInfo("Password dikosongkan")

WebUI.click(findTestObject('Object Repository/Login Page/btn_Login'))

// Verifikasi: Pesan error "Password is required" muncul
WebUI.waitForElementVisible(findTestObject('Object Repository/Login Page/lbl_ErrorMessage'), 10)
String errorMessage = WebUI.getText(findTestObject('Object Repository/Login Page/lbl_ErrorMessage'))
WebUI.verifyMatch(errorMessage, '.*Password is required.*', true)
KeywordUtil.markPassed("TC_Login_006 PASSED: Error 'Password is required' - ${errorMessage}")

WebUI.closeBrowser()
