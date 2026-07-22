import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable

/**
 * TC_Products_003 - Remove produk dari halaman Products (setelah ditambahkan)
 * 
 * Pre-condition  : User sudah login sebagai standard_user
 * Test Steps     :
 *   1. Login ke aplikasi
 *   2. Klik "Add to Cart" pada Sauce Labs Bike Light
 *   3. Verifikasi badge cart = 1
 *   4. Klik "Remove" pada Sauce Labs Bike Light
 *   5. Verifikasi badge cart tidak tampil (hilang)
 * Expected Result: Produk dihapus dari cart, badge cart menghilang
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

// Step 2: Tambah Bike Light ke cart
WebUI.click(findTestObject('Object Repository/Product Page/btn_AddBikeLight'))
String badgeCount = WebUI.getText(findTestObject('Object Repository/Product Page/lbl_CartBadge'))
WebUI.verifyEqual(Integer.parseInt(badgeCount), 1)
KeywordUtil.logInfo("Bike Light ditambahkan, badge = ${badgeCount}")

// Step 4: Klik Remove (tombol berubah jadi Remove setelah Add)
// Selector untuk tombol Remove Bike Light
WebUI.click(findTestObject('Object Repository/Product Page/btn_RemoveBikeLight'))
KeywordUtil.logInfo("Remove diklik untuk Bike Light")

// Step 5: Verifikasi badge cart tidak tampil
WebUI.waitForElementNotPresent(findTestObject('Object Repository/Product Page/lbl_CartBadge'), 5)
boolean badgePresent = WebUI.verifyElementNotPresent(findTestObject('Object Repository/Product Page/lbl_CartBadge'), 3)
KeywordUtil.markPassed("TC_Products_003 PASSED: Produk berhasil dihapus dari cart, badge tidak tampil")

WebUI.closeBrowser()
