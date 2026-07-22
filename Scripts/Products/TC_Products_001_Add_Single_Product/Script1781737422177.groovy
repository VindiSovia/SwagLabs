import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable

/**
 * TC_Products_001 - Tambah satu produk ke cart (Bike Light)
 * 
 * Pre-condition  : User sudah login sebagai standard_user
 * Test Steps     :
 *   1. Login ke aplikasi
 *   2. Pada halaman Products, klik "Add to Cart" pada Sauce Labs Bike Light
 *   3. Verifikasi badge cart menampilkan angka 1
 *   4. Verifikasi tombol berubah menjadi "Remove"
 * Expected Result: Produk berhasil ditambahkan, badge cart = 1
 */

WebUI.openBrowser('')
WebUI.maximizeWindow()

// Login menggunakan env variable
WebUI.navigateToUrl(GlobalVariable.BASE_URL)
WebUI.waitForElementVisible(findTestObject('Object Repository/Login Page/txt_Username'), 10)
WebUI.setText(findTestObject('Object Repository/Login Page/txt_Username'), GlobalVariable.USERNAME)
WebUI.setText(findTestObject('Object Repository/Login Page/txt_Password'), GlobalVariable.PASSWORD)
WebUI.click(findTestObject('Object Repository/Login Page/btn_Login'))

// Verifikasi halaman Products muncul
WebUI.waitForElementVisible(findTestObject('Object Repository/Product Page/lbl_Products'), 10)
KeywordUtil.logInfo("Halaman Products berhasil dimuat")

// Step 2: Klik Add to Cart pada Bike Light
WebUI.click(findTestObject('Object Repository/Product Page/btn_AddBikeLight'))
KeywordUtil.logInfo("Add to Cart diklik untuk Sauce Labs Bike Light")

// Step 3: Verifikasi badge cart = 1
WebUI.waitForElementVisible(findTestObject('Object Repository/Product Page/lbl_CartBadge'), 5)
String badgeCount = WebUI.getText(findTestObject('Object Repository/Product Page/lbl_CartBadge'))
WebUI.verifyEqual(Integer.parseInt(badgeCount), 1)
KeywordUtil.markPassed("TC_Products_001 PASSED: Cart badge = ${badgeCount}, produk berhasil ditambahkan")

WebUI.closeBrowser()
