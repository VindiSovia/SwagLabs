import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable

/**
 * TC_Checkout_002 - Checkout dengan First Name kosong
 * 
 * Pre-condition  : User sudah login, produk sudah di cart, sudah di halaman Checkout: Your Information
 * Test Steps     :
 *   1. Login dan tambah produk ke cart, navigasi ke checkout
 *   2. Kosongkan First Name, isi Last Name dan Zip Code
 *   3. Klik Continue
 * Expected Result: Muncul error "First Name is required"
 */

WebUI.openBrowser('')
WebUI.maximizeWindow()

// Setup: Login dan navigasi ke checkout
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

// Step 2: Kosongkan First Name, isi yang lain
WebUI.clearText(findTestObject('Object Repository/Checkout Page/txt_FirstName'))
KeywordUtil.logInfo("First Name dikosongkan")

WebUI.clearText(findTestObject('Object Repository/Checkout Page/txt_LastName'))
WebUI.setText(findTestObject('Object Repository/Checkout Page/txt_LastName'), GlobalVariable.CUSTOMER_LAST_NAME)

WebUI.clearText(findTestObject('Object Repository/Checkout Page/txt_ZipCode'))
WebUI.setText(findTestObject('Object Repository/Checkout Page/txt_ZipCode'), GlobalVariable.CUSTOMER_ZIP)

// Step 3: Klik Continue
WebUI.click(findTestObject('Object Repository/Checkout Page/btn_Continue'))

// Verifikasi: Error "First Name is required"
WebUI.waitForElementVisible(findTestObject('Object Repository/Checkout Page/lbl_ErrorMessage'), 10)
String errorMessage = WebUI.getText(findTestObject('Object Repository/Checkout Page/lbl_ErrorMessage'))
WebUI.verifyMatch(errorMessage, '.*First Name is required.*', true)
KeywordUtil.markPassed("TC_Checkout_002 PASSED: Error 'First Name is required' - ${errorMessage}")

WebUI.closeBrowser()
