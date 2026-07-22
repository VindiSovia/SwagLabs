import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable

/**
 * TC_Cart_002 - Remove produk dari halaman Cart
 * 
 * Pre-condition  : User sudah login, produk sudah ada di cart
 * Test Steps     :
 *   1. Login ke aplikasi
 *   2. Tambah produk ke cart
 *   3. Navigasi ke halaman cart
 *   4. Klik tombol "Remove"
 *   5. Verifikasi cart kosong
 * Expected Result: Produk berhasil dihapus dari cart, cart menjadi kosong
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
KeywordUtil.logInfo("Bike Light ditambahkan ke cart")

// Navigasi ke halaman cart
WebUI.click(findTestObject('Object Repository/Product Page/icon_Cart'))
WebUI.waitForElementVisible(findTestObject('Object Repository/Cart Page/lbl_YourCart'), 10)

// Verifikasi produk ada di cart
WebUI.verifyElementPresent(findTestObject('Object Repository/Cart Page/lbl_ItemName'), 5)

// Step 4: Klik Remove
WebUI.click(findTestObject('Object Repository/Cart Page/btn_RemoveItem'))
KeywordUtil.logInfo("Tombol Remove diklik pada halaman Cart")

// Step 5: Verifikasi item dihapus dari cart
WebUI.waitForElementNotPresent(findTestObject('Object Repository/Cart Page/lbl_ItemName'), 5)
boolean itemPresent = WebUI.verifyElementNotPresent(findTestObject('Object Repository/Cart Page/lbl_ItemName'), 3)

// Verifikasi badge cart di header tidak tampil lagi
WebUI.verifyElementNotPresent(findTestObject('Object Repository/Product Page/lbl_CartBadge'), 3)
KeywordUtil.markPassed("TC_Cart_002 PASSED: Produk berhasil dihapus dari halaman cart")

WebUI.closeBrowser()
