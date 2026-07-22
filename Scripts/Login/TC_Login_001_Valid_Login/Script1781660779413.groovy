import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable
import keywords.SwagLabsKeywords as Swag

/**
 * TC_Login_001 - Login dengan kredensial yang valid
 * 
 * Pre-condition  : Browser terbuka, aplikasi Swag Labs dapat diakses
 * Test Steps     :
 *   1. Navigasi ke URL aplikasi
 *   2. Input username valid (standard_user) dari env variable
 *   3. Input password valid (secret_sauce) dari env variable
 *   4. Klik tombol Login
 * Expected Result: Berhasil login, diarahkan ke halaman Products
 */

WebUI.openBrowser('')
WebUI.maximizeWindow()

// Step 1: Navigasi ke halaman login
WebUI.navigateToUrl(GlobalVariable.BASE_URL)
KeywordUtil.logInfo("Navigasi ke: ${GlobalVariable.BASE_URL}")

// Step 2: Verifikasi halaman login muncul
WebUI.waitForElementVisible(findTestObject('Object Repository/Login Page/txt_Username'), 10)
WebUI.verifyElementVisible(findTestObject('Object Repository/Login Page/txt_Username'))

// Step 3: Input username dari environment variable
WebUI.clearText(findTestObject('Object Repository/Login Page/txt_Username'))
WebUI.setText(findTestObject('Object Repository/Login Page/txt_Username'), GlobalVariable.USERNAME)
KeywordUtil.logInfo("Username diinput: ${GlobalVariable.USERNAME}")

// Step 4: Input password dari environment variable
WebUI.clearText(findTestObject('Object Repository/Login Page/txt_Password'))
WebUI.setText(findTestObject('Object Repository/Login Page/txt_Password'), GlobalVariable.PASSWORD)
KeywordUtil.logInfo("Password diinput: [HIDDEN]")

// Step 5: Klik tombol Login
WebUI.click(findTestObject('Object Repository/Login Page/btn_Login'))
KeywordUtil.logInfo("Tombol Login diklik")

// Verifikasi: Halaman Products ditampilkan setelah login berhasil
WebUI.waitForElementVisible(findTestObject('Object Repository/Product Page/lbl_Products'), 10)
WebUI.verifyElementVisible(findTestObject('Object Repository/Product Page/lbl_Products'))

String currentUrl = WebUI.getUrl()
WebUI.verifyMatch(currentUrl, '.*/inventory.html', true)
KeywordUtil.markPassed("TC_Login_001 PASSED: Login berhasil dengan kredensial valid")

WebUI.closeBrowser()
