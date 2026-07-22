import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable

/**
 * TC_Checkout_003 - Checkout dengan Last Name kosong
 * 
 * Pre-condition  : User sudah login, produk sudah di cart
 * Test Steps     :
 *   1. Login, tambah produk, navigasi ke halaman Checkout: Your Information
 *   2. Isi First Name, kosongkan Last Name, isi Zip Code
 *   3. Klik Continue
 * Expected Result: Muncul error "Last Name is required"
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

// Step 2: Isi First Name, kosongkan Last Name
WebUI.clearText(findTestObject('Object Repository/Checkout Page/txt_FirstName'))
WebUI.setText(findTestObject('Object Repository/Checkout Page/txt_FirstName'), GlobalVariable.CUSTOMER_FIRST_NAME)

WebUI.clearText(findTestObject('Object Repository/Checkout Page/txt_LastName'))
KeywordUtil.logInfo("Last Name dikosongkan")

WebUI.clearText(findTestObject('Object Repository/Checkout Page/txt_ZipCode'))
WebUI.setText(findTestObject('Object Repository/Checkout Page/txt_ZipCode'), GlobalVariable.CUSTOMER_ZIP)

// Step 3: Klik Continue
WebUI.click(findTestObject('Object Repository/Checkout Page/btn_Continue'))

// Verifikasi: Error "Last Name is required"
WebUI.waitForElementVisible(findTestObject('Object Repository/Checkout Page/lbl_ErrorMessage'), 10)
String errorMessage = WebUI.getText(findTestObject('Object Repository/Checkout Page/lbl_ErrorMessage'))
WebUI.verifyMatch(errorMessage, '.*Last Name is required.*', true)
KeywordUtil.markPassed("TC_Checkout_003 PASSED: Error 'Last Name is required' - ${errorMessage}")

WebUI.closeBrowser()
