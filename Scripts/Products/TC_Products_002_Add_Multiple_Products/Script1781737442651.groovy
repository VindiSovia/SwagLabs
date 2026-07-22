import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable

/**
 * TC_Products_002 - Tambah beberapa produk ke cart sekaligus
 * 
 * Pre-condition  : User sudah login sebagai standard_user
 * Test Steps     :
 *   1. Login ke aplikasi
 *   2. Klik "Add to Cart" pada Sauce Labs Backpack
 *   3. Klik "Add to Cart" pada Sauce Labs Bike Light
 *   4. Verifikasi badge cart menampilkan angka 2
 * Expected Result: 2 produk berhasil ditambahkan, badge cart = 2
 */

WebUI.openBrowser('')
WebUI.maximizeWindow()

// Login menggunakan env variable
WebUI.navigateToUrl(GlobalVariable.BASE_URL)
WebUI.waitForElementVisible(findTestObject('Object Repository/Login Page/txt_Username'), 10)
WebUI.setText(findTestObject('Object Repository/Login Page/txt_Username'), GlobalVariable.USERNAME)
WebUI.setText(findTestObject('Object Repository/Login Page/txt_Password'), GlobalVariable.PASSWORD)
WebUI.click(findTestObject('Object Repository/Login Page/btn_Login'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Product Page/lbl_Products'), 10)

// Tambah Backpack
WebUI.click(findTestObject('Object Repository/Product Page/btn_AddBackpack'))
KeywordUtil.logInfo("Sauce Labs Backpack ditambahkan ke cart")

// Verifikasi badge = 1
String badgeCount = WebUI.getText(findTestObject('Object Repository/Product Page/lbl_CartBadge'))
WebUI.verifyEqual(Integer.parseInt(badgeCount), 1)

// Tambah Bike Light
WebUI.click(findTestObject('Object Repository/Product Page/btn_AddBikeLight'))
KeywordUtil.logInfo("Sauce Labs Bike Light ditambahkan ke cart")

// Verifikasi badge = 2
badgeCount = WebUI.getText(findTestObject('Object Repository/Product Page/lbl_CartBadge'))
WebUI.verifyEqual(Integer.parseInt(badgeCount), 2)
KeywordUtil.markPassed("TC_Products_002 PASSED: Dua produk berhasil ditambahkan, badge cart = ${badgeCount}")

WebUI.closeBrowser()
