import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable

/**
 * TC_Checkout_001 - Complete checkout flow (Happy Path / End-to-End)
 * 
 * Pre-condition  : Browser terbuka, aplikasi dapat diakses
 * Test Steps     :
 *   1. Login sebagai standard_user (env variable)
 *   2. Tambah Sauce Labs Bike Light ke cart
 *   3. Navigasi ke halaman Cart
 *   4. Klik Checkout
 *   5. Isi First Name: Vindi (env), Last Name: Sovia (env), Zip: 12345 (env)
 *   6. Klik Continue
 *   7. Verifikasi halaman Overview: nama produk, harga, pajak, total
 *   8. Klik Finish
 *   9. Verifikasi halaman "Checkout: Complete!"
 * Expected Result: Checkout berhasil, muncul halaman konfirmasi dengan pesan sukses
 */

WebUI.openBrowser('')
WebUI.maximizeWindow()

// STEP 1: Login menggunakan env variable
WebUI.navigateToUrl(GlobalVariable.BASE_URL)
WebUI.waitForElementVisible(findTestObject('Object Repository/Login Page/txt_Username'), 10)
WebUI.setText(findTestObject('Object Repository/Login Page/txt_Username'), GlobalVariable.USERNAME)
WebUI.setText(findTestObject('Object Repository/Login Page/txt_Password'), GlobalVariable.PASSWORD)
WebUI.click(findTestObject('Object Repository/Login Page/btn_Login'))
WebUI.waitForElementVisible(findTestObject('Object Repository/Product Page/lbl_Products'), 10)
KeywordUtil.logInfo("Login berhasil sebagai: ${GlobalVariable.USERNAME}")

// STEP 2: Tambah Bike Light ke cart
WebUI.click(findTestObject('Object Repository/Product Page/btn_AddBikeLight'))
KeywordUtil.logInfo("Sauce Labs Bike Light ditambahkan ke cart")

// STEP 3: Navigasi ke halaman Cart
WebUI.click(findTestObject('Object Repository/Product Page/icon_Cart'))
WebUI.waitForElementVisible(findTestObject('Object Repository/Cart Page/lbl_YourCart'), 10)
WebUI.verifyElementVisible(findTestObject('Object Repository/Cart Page/lbl_YourCart'))
KeywordUtil.logInfo("Halaman Cart terbuka")

// Verifikasi produk di cart
WebUI.verifyElementPresent(findTestObject('Object Repository/Cart Page/lbl_ItemName'), 5)
String cartItemName = WebUI.getText(findTestObject('Object Repository/Cart Page/lbl_ItemName'))
WebUI.verifyMatch(cartItemName, 'Sauce Labs Bike Light', false)
KeywordUtil.logInfo("Item di cart terverifikasi: ${cartItemName}")

// STEP 4: Klik Checkout
WebUI.click(findTestObject('Object Repository/Cart Page/btn_Checkout'))
KeywordUtil.logInfo("Tombol Checkout diklik")

// Verifikasi halaman Checkout: Your Information
WebUI.waitForElementVisible(findTestObject('Object Repository/Checkout Page/txt_FirstName'), 10)
KeywordUtil.logInfo("Halaman 'Checkout: Your Information' terbuka")

// STEP 5: Isi data customer dari env variable
WebUI.clearText(findTestObject('Object Repository/Checkout Page/txt_FirstName'))
WebUI.setText(findTestObject('Object Repository/Checkout Page/txt_FirstName'), GlobalVariable.CUSTOMER_FIRST_NAME)
KeywordUtil.logInfo("First Name diisi: ${GlobalVariable.CUSTOMER_FIRST_NAME}")

WebUI.clearText(findTestObject('Object Repository/Checkout Page/txt_LastName'))
WebUI.setText(findTestObject('Object Repository/Checkout Page/txt_LastName'), GlobalVariable.CUSTOMER_LAST_NAME)
KeywordUtil.logInfo("Last Name diisi: ${GlobalVariable.CUSTOMER_LAST_NAME}")

WebUI.clearText(findTestObject('Object Repository/Checkout Page/txt_ZipCode'))
WebUI.setText(findTestObject('Object Repository/Checkout Page/txt_ZipCode'), GlobalVariable.CUSTOMER_ZIP)
KeywordUtil.logInfo("Zip Code diisi: ${GlobalVariable.CUSTOMER_ZIP}")

// STEP 6: Klik Continue
WebUI.click(findTestObject('Object Repository/Checkout Page/btn_Continue'))
KeywordUtil.logInfo("Tombol Continue diklik")

// STEP 7: Verifikasi halaman Checkout Overview
WebUI.waitForElementVisible(findTestObject('Object Repository/Checkout Page/lbl_ItemTotal'), 10)
KeywordUtil.logInfo("Halaman 'Checkout: Overview' terbuka")

// Verifikasi nama produk di overview
String overviewItemName = WebUI.getText(findTestObject('Object Repository/Cart Page/lbl_ItemName'))
WebUI.verifyMatch(overviewItemName, 'Sauce Labs Bike Light', false)
KeywordUtil.logInfo("Nama produk di overview terverifikasi: ${overviewItemName}")

// Verifikasi harga produk
String itemTotal = WebUI.getText(findTestObject('Object Repository/Checkout Page/lbl_ItemTotal'))
WebUI.verifyMatch(itemTotal, '.*9\\.99.*', true)
KeywordUtil.logInfo("Item total terverifikasi: ${itemTotal}")

// Verifikasi pajak
String tax = WebUI.getText(findTestObject('Object Repository/Checkout Page/lbl_Tax'))
WebUI.verifyMatch(tax, '.*0\\.80.*', true)
KeywordUtil.logInfo("Tax terverifikasi: ${tax}")

// Verifikasi total keseluruhan
String total = WebUI.getText(findTestObject('Object Repository/Checkout Page/lbl_Total'))
WebUI.verifyMatch(total, '.*10\\.79.*', true)
KeywordUtil.logInfo("Total keseluruhan terverifikasi: ${total}")

// STEP 8: Klik Finish
WebUI.click(findTestObject('Object Repository/Checkout Page/btn_Finish'))
KeywordUtil.logInfo("Tombol Finish diklik")

// STEP 9: Verifikasi halaman Complete
WebUI.waitForElementVisible(findTestObject('Object Repository/Confirmation Page/lbl_CheckoutComplete'), 10)
WebUI.verifyElementVisible(findTestObject('Object Repository/Confirmation Page/lbl_CheckoutComplete'))

String confirmationText = WebUI.getText(findTestObject('Object Repository/Confirmation Page/lbl_CheckoutComplete'))
WebUI.verifyMatch(confirmationText, 'Thank you for your order!', false)
KeywordUtil.logInfo("Konfirmasi checkout: ${confirmationText}")

// Verifikasi teks konfirmasi detail
String completeText = WebUI.getText(findTestObject('Object Repository/Confirmation Page/lbl_CompleteText'))
WebUI.verifyMatch(completeText, '.*dispatched.*', true)
KeywordUtil.logInfo("Teks konfirmasi: ${completeText}")

// Verifikasi icon checkmark muncul
WebUI.verifyElementVisible(findTestObject('Object Repository/Confirmation Page/icon_Checkmark'))

KeywordUtil.markPassed("TC_Checkout_001 PASSED: Complete checkout flow berhasil! Order dikonfirmasi.")

WebUI.closeBrowser()
