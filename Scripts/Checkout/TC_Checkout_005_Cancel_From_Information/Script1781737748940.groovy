import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable

/**
 * TC_Checkout_005 - Cancel dari halaman Checkout: Your Information
 * 
 * Pre-condition  : User sudah di halaman Checkout: Your Information
 * Test Steps     :
 *   1. Login, tambah produk, masuk ke halaman Checkout: Your Information
 *   2. Klik tombol "Cancel"
 *   3. Verifikasi kembali ke halaman Cart
 * Expected Result: User kembali ke halaman Cart, item masih ada
 */

WebUI.openBrowser('')
WebUI.maximizeWindow()

// Setup
WebUI.navigateToUrl(GlobalVariable.BASE_URL)
WebUI.waitForElementVisible(findTestObject('Object Repository/Login Page/txt_Username'), 10)
WebUI.setText(findTestObject('Object Repository/Login Page/txt_Username'), GlobalVariable.USERNAME)
WebUI.setText(findTestObject('Object Repository/Login Page/txt_Password'), GlobalVariable.PASSWORD)
WebUI.click(findTestObject('Object Repository/Login Page/btn_Login'))
WebUI.waitForElementVisible(findTestObject('Object Repository/Product Page/lbl_Products'), 10)
WebUI.click(findTestObject('Object Repository/Product Page/btn_AddBikeLight'))
WebUI.click(findTestObject('Object Repository/Product Page/icon_Cart'))
WebUI.waitForElementVisible(findTestObject('Object Repository/Cart Page/btn_Checkout'), 10)
WebUI.click(findTestObject('Object Repository/Cart Page/btn_Checkout'))
WebUI.waitForElementVisible(findTestObject('Object Repository/Checkout Page/txt_FirstName'), 10)

// Step 2: Klik Cancel
WebUI.click(findTestObject('Object Repository/Checkout Page/btn_Cancel'))
KeywordUtil.logInfo("Tombol Cancel diklik dari halaman Checkout Info")

// Step 3: Verifikasi kembali ke halaman Cart
WebUI.waitForElementVisible(findTestObject('Object Repository/Cart Page/lbl_YourCart'), 10)
WebUI.verifyElementVisible(findTestObject('Object Repository/Cart Page/lbl_YourCart'))

// Item masih ada di cart
WebUI.verifyElementPresent(findTestObject('Object Repository/Cart Page/lbl_ItemName'), 5)
KeywordUtil.markPassed("TC_Checkout_005 PASSED: Kembali ke Cart setelah Cancel, item masih ada")

WebUI.closeBrowser()
