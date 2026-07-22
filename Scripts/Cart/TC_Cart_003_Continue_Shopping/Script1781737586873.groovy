import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable

/**
 * TC_Cart_003 - Klik Continue Shopping dari halaman Cart
 * 
 * Pre-condition  : User sudah di halaman Cart
 * Test Steps     :
 *   1. Login ke aplikasi
 *   2. Tambah produk ke cart dan navigasi ke cart
 *   3. Klik tombol "Continue Shopping"
 *   4. Verifikasi kembali ke halaman Products
 * Expected Result: User kembali ke halaman Products, item di cart tetap ada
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

// Tambah Bike Light ke cart
WebUI.click(findTestObject('Object Repository/Product Page/btn_AddBikeLight'))

// Navigasi ke halaman cart
WebUI.click(findTestObject('Object Repository/Product Page/icon_Cart'))
WebUI.waitForElementVisible(findTestObject('Object Repository/Cart Page/lbl_YourCart'), 10)

// Step 3: Klik Continue Shopping
WebUI.click(findTestObject('Object Repository/Cart Page/btn_ContinueShopping'))
KeywordUtil.logInfo("Tombol Continue Shopping diklik")

// Step 4: Verifikasi kembali ke halaman Products
WebUI.waitForElementVisible(findTestObject('Object Repository/Product Page/lbl_Products'), 10)
WebUI.verifyElementVisible(findTestObject('Object Repository/Product Page/lbl_Products'))

// Verifikasi badge cart masih menampilkan 1 (item tidak hilang)
String badgeCount = WebUI.getText(findTestObject('Object Repository/Product Page/lbl_CartBadge'))
WebUI.verifyEqual(Integer.parseInt(badgeCount), 1)
KeywordUtil.markPassed("TC_Cart_003 PASSED: Kembali ke halaman Products, cart badge = ${badgeCount}")

WebUI.closeBrowser()
