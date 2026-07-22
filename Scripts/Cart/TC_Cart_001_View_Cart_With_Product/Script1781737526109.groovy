import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable

/**
 * TC_Cart_001 - Verifikasi produk tampil benar di halaman Cart
 * 
 * Pre-condition  : User sudah login, produk sudah ditambahkan ke cart
 * Test Steps     :
 *   1. Login ke aplikasi
 *   2. Tambah Sauce Labs Bike Light ke cart
 *   3. Klik icon cart
 *   4. Verifikasi halaman Your Cart terbuka
 *   5. Verifikasi nama produk = "Sauce Labs Bike Light"
 *   6. Verifikasi harga = $9.99
 *   7. Verifikasi quantity = 1
 * Expected Result: Halaman cart menampilkan produk yang benar dengan detail yang sesuai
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
KeywordUtil.logInfo("Sauce Labs Bike Light ditambahkan ke cart")

// Step 3: Navigasi ke halaman cart
WebUI.click(findTestObject('Object Repository/Product Page/icon_Cart'))
KeywordUtil.logInfo("Navigasi ke halaman Cart")

// Step 4: Verifikasi halaman Your Cart
WebUI.waitForElementVisible(findTestObject('Object Repository/Cart Page/lbl_YourCart'), 10)
WebUI.verifyElementVisible(findTestObject('Object Repository/Cart Page/lbl_YourCart'))

// Step 5: Verifikasi nama produk
String itemName = WebUI.getText(findTestObject('Object Repository/Cart Page/lbl_ItemName'))
WebUI.verifyMatch(itemName, 'Sauce Labs Bike Light', false)
KeywordUtil.logInfo("Nama produk terverifikasi: ${itemName}")

// Step 6: Verifikasi harga produk
String itemPrice = WebUI.getText(findTestObject('Object Repository/Cart Page/lbl_ItemPrice'))
WebUI.verifyMatch(itemPrice, '\\$9\\.99', true)
KeywordUtil.logInfo("Harga produk terverifikasi: ${itemPrice}")

// Step 7: Verifikasi quantity = 1
String itemQty = WebUI.getText(findTestObject('Object Repository/Cart Page/lbl_ItemQty'))
WebUI.verifyMatch(itemQty, '1', false)
KeywordUtil.logInfo("Quantity terverifikasi: ${itemQty}")

KeywordUtil.markPassed("TC_Cart_001 PASSED: Produk tampil benar di halaman cart")

WebUI.closeBrowser()
