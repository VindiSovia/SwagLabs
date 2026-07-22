import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable

/**
 * TC_Checkout_006 - Cancel dari halaman Checkout: Overview
 * 
 * Pre-condition  : User sudah di halaman Checkout: Overview
 * Test Steps     :
 *   1. Login, tambah produk, isi data checkout, masuk ke Overview
 *   2. Klik tombol "Cancel" di halaman Overview
 *   3. Verifikasi kembali ke halaman Products
 * Expected Result: User kembali ke halaman Products
 */

WebUI.openBrowser('')
WebUI.maximizeWindow()

// Setup: login dan masuk ke overview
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

// Isi data checkout
WebUI.setText(findTestObject('Object Repository/Checkout Page/txt_FirstName'), GlobalVariable.CUSTOMER_FIRST_NAME)
WebUI.setText(findTestObject('Object Repository/Checkout Page/txt_LastName'), GlobalVariable.CUSTOMER_LAST_NAME)
WebUI.setText(findTestObject('Object Repository/Checkout Page/txt_ZipCode'), GlobalVariable.CUSTOMER_ZIP)
WebUI.click(findTestObject('Object Repository/Checkout Page/btn_Continue'))

// Verifikasi di halaman Overview
WebUI.waitForElementVisible(findTestObject('Object Repository/Checkout Page/btn_Finish'), 10)
KeywordUtil.logInfo("Halaman Checkout Overview terbuka")

// Step 2: Klik Cancel dari halaman Overview
WebUI.click(findTestObject('Object Repository/Checkout Page/btn_Cancel'))
KeywordUtil.logInfo("Tombol Cancel diklik dari halaman Overview")

// Step 3: Verifikasi kembali ke halaman Products
WebUI.waitForElementVisible(findTestObject('Object Repository/Product Page/lbl_Products'), 10)
WebUI.verifyElementVisible(findTestObject('Object Repository/Product Page/lbl_Products'))
KeywordUtil.markPassed("TC_Checkout_006 PASSED: Kembali ke halaman Products setelah Cancel dari Overview")

WebUI.closeBrowser()
