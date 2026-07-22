import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable

/**
 * TC_Checkout_007 - Klik "Back Home" dari halaman Checkout Complete
 * 
 * Pre-condition  : Checkout sudah berhasil, user di halaman Confirmation
 * Test Steps     :
 *   1. Lakukan complete checkout flow
 *   2. Dari halaman Checkout Complete, klik "Back Home"
 *   3. Verifikasi kembali ke halaman Products
 *   4. Verifikasi cart badge sudah kosong (0)
 * Expected Result: Kembali ke halaman Products dengan cart kosong
 */

WebUI.openBrowser('')
WebUI.maximizeWindow()

// Setup: Complete checkout flow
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

WebUI.setText(findTestObject('Object Repository/Checkout Page/txt_FirstName'), GlobalVariable.CUSTOMER_FIRST_NAME)
WebUI.setText(findTestObject('Object Repository/Checkout Page/txt_LastName'), GlobalVariable.CUSTOMER_LAST_NAME)
WebUI.setText(findTestObject('Object Repository/Checkout Page/txt_ZipCode'), GlobalVariable.CUSTOMER_ZIP)
WebUI.click(findTestObject('Object Repository/Checkout Page/btn_Continue'))
WebUI.waitForElementVisible(findTestObject('Object Repository/Checkout Page/btn_Finish'), 10)
WebUI.click(findTestObject('Object Repository/Checkout Page/btn_Finish'))

// Verifikasi di halaman Confirmation
WebUI.waitForElementVisible(findTestObject('Object Repository/Confirmation Page/lbl_CheckoutComplete'), 10)
KeywordUtil.logInfo("Halaman Checkout Complete terbuka")

// Step 2: Klik Back Home
WebUI.click(findTestObject('Object Repository/Confirmation Page/btn_BackHome'))
KeywordUtil.logInfo("Tombol Back Home diklik")

// Step 3: Verifikasi kembali ke halaman Products
WebUI.waitForElementVisible(findTestObject('Object Repository/Product Page/lbl_Products'), 10)
WebUI.verifyElementVisible(findTestObject('Object Repository/Product Page/lbl_Products'))

// Step 4: Verifikasi cart kosong (badge tidak tampil)
WebUI.verifyElementNotPresent(findTestObject('Object Repository/Product Page/lbl_CartBadge'), 5)
KeywordUtil.markPassed("TC_Checkout_007 PASSED: Kembali ke Products, cart kosong setelah checkout selesai")

WebUI.closeBrowser()
