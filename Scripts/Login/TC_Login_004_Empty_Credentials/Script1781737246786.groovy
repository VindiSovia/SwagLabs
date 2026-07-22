import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable

/**
 * TC_Login_004 - Login dengan username dan password kosong
 * 
 * Pre-condition  : Browser terbuka, aplikasi Swag Labs dapat diakses
 * Test Steps     :
 *   1. Navigasi ke URL aplikasi
 *   2. Tidak input username (kosong)
 *   3. Tidak input password (kosong)
 *   4. Klik tombol Login
 * Expected Result: Muncul pesan error "Username is required"
 */

WebUI.openBrowser('')
WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.BASE_URL)
WebUI.waitForElementVisible(findTestObject('Object Repository/Login Page/txt_Username'), 10)

// Tidak mengisi username dan password (biarkan kosong)
WebUI.clearText(findTestObject('Object Repository/Login Page/txt_Username'))
WebUI.clearText(findTestObject('Object Repository/Login Page/txt_Password'))
KeywordUtil.logInfo("Username dan Password dikosongkan")

WebUI.click(findTestObject('Object Repository/Login Page/btn_Login'))

// Verifikasi: Pesan error "Username is required" muncul
WebUI.waitForElementVisible(findTestObject('Object Repository/Login Page/lbl_ErrorMessage'), 10)
String errorMessage = WebUI.getText(findTestObject('Object Repository/Login Page/lbl_ErrorMessage'))
WebUI.verifyMatch(errorMessage, '.*Username is required.*', true)
KeywordUtil.markPassed("TC_Login_004 PASSED: Error 'Username is required' - ${errorMessage}")

WebUI.closeBrowser()
