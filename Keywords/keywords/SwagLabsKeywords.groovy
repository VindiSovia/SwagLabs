package keywords

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable

/**
 * Custom Keywords untuk Swag Labs Test Automation
 * Berisi helper methods yang digunakan di berbagai test case
 */
class SwagLabsKeywords {

    /**
     * Login ke aplikasi Swag Labs
     * @param username - username yang akan digunakan
     * @param password - password yang akan digunakan
     */
    @Keyword
    def login(String username, String password) {
        WebUI.navigateToUrl(GlobalVariable.BASE_URL)
        WebUI.waitForElementVisible(findTestObject('Object Repository/Login Page/txt_Username'), 10)
        WebUI.clearText(findTestObject('Object Repository/Login Page/txt_Username'))
        WebUI.setText(findTestObject('Object Repository/Login Page/txt_Username'), username)
        WebUI.clearText(findTestObject('Object Repository/Login Page/txt_Password'))
        WebUI.setText(findTestObject('Object Repository/Login Page/txt_Password'), password)
        WebUI.click(findTestObject('Object Repository/Login Page/btn_Login'))
        KeywordUtil.logInfo("Login attempted with username: ${username}")
    }

    /**
     * Verifikasi login berhasil dengan mengecek elemen pada halaman produk
     */
    @Keyword
    def verifyLoginSuccess() {
        WebUI.waitForElementVisible(findTestObject('Object Repository/Product Page/lbl_Products'), 10)
        boolean isVisible = WebUI.verifyElementVisible(findTestObject('Object Repository/Product Page/lbl_Products'))
        if (isVisible) {
            KeywordUtil.logInfo("Login berhasil - Halaman Products ditampilkan")
        } else {
            KeywordUtil.markFailed("Login gagal - Halaman Products tidak ditampilkan")
        }
    }

    /**
     * Verifikasi pesan error login
     * @param expectedMessage - pesan error yang diharapkan
     */
    @Keyword
    def verifyLoginError(String expectedMessage) {
        WebUI.waitForElementVisible(findTestObject('Object Repository/Login Page/lbl_ErrorMessage'), 10)
        String actualMessage = WebUI.getText(findTestObject('Object Repository/Login Page/lbl_ErrorMessage'))
        WebUI.verifyMatch(actualMessage, expectedMessage, false)
        KeywordUtil.logInfo("Error message terverifikasi: ${actualMessage}")
    }

    /**
     * Tambahkan produk ke cart berdasarkan nama produk
     * @param productName - nama produk yang akan ditambahkan
     */
    @Keyword
    def addProductToCart(String productName) {
        WebUI.waitForElementVisible(findTestObject('Object Repository/Product Page/lbl_Products'), 10)
        switch(productName.toLowerCase()) {
            case 'sauce labs bike light':
                WebUI.click(findTestObject('Object Repository/Product Page/btn_AddBikeLight'))
                break
            case 'sauce labs backpack':
                WebUI.click(findTestObject('Object Repository/Product Page/btn_AddBackpack'))
                break
            case 'sauce labs bolt t-shirt':
                WebUI.click(findTestObject('Object Repository/Product Page/btn_AddBoltTShirt'))
                break
            case 'sauce labs fleece jacket':
                WebUI.click(findTestObject('Object Repository/Product Page/btn_AddFleeceJacket'))
                break
            default:
                KeywordUtil.markFailed("Produk tidak ditemukan: ${productName}")
        }
        KeywordUtil.logInfo("Produk ditambahkan ke cart: ${productName}")
    }

    /**
     * Verifikasi badge cart menampilkan jumlah yang benar
     * @param expectedCount - jumlah item yang diharapkan di cart
     */
    @Keyword
    def verifyCartBadgeCount(int expectedCount) {
        WebUI.waitForElementVisible(findTestObject('Object Repository/Product Page/lbl_CartBadge'), 10)
        String badgeText = WebUI.getText(findTestObject('Object Repository/Product Page/lbl_CartBadge'))
        WebUI.verifyEqual(Integer.parseInt(badgeText), expectedCount)
        KeywordUtil.logInfo("Cart badge count terverifikasi: ${badgeText}")
    }

    /**
     * Navigasi ke halaman cart
     */
    @Keyword
    def goToCart() {
        WebUI.click(findTestObject('Object Repository/Product Page/icon_Cart'))
        WebUI.waitForElementVisible(findTestObject('Object Repository/Cart Page/lbl_YourCart'), 10)
        KeywordUtil.logInfo("Navigasi ke halaman Cart berhasil")
    }

    /**
     * Isi data informasi customer pada halaman checkout
     * @param firstName - nama depan customer
     * @param lastName - nama belakang customer
     * @param zipCode - kode pos customer
     */
    @Keyword
    def fillCheckoutInformation(String firstName, String lastName, String zipCode) {
        WebUI.waitForElementVisible(findTestObject('Object Repository/Checkout Page/txt_FirstName'), 10)
        WebUI.clearText(findTestObject('Object Repository/Checkout Page/txt_FirstName'))
        WebUI.setText(findTestObject('Object Repository/Checkout Page/txt_FirstName'), firstName)
        WebUI.clearText(findTestObject('Object Repository/Checkout Page/txt_LastName'))
        WebUI.setText(findTestObject('Object Repository/Checkout Page/txt_LastName'), lastName)
        WebUI.clearText(findTestObject('Object Repository/Checkout Page/txt_ZipCode'))
        WebUI.setText(findTestObject('Object Repository/Checkout Page/txt_ZipCode'), zipCode)
        KeywordUtil.logInfo("Data customer diisi: ${firstName} ${lastName}, ZIP: ${zipCode}")
    }

    /**
     * Logout dari aplikasi
     */
    @Keyword
    def logout() {
        WebUI.click(findTestObject('Object Repository/Product Page/icon_HamburgerMenu'))
        WebUI.waitForElementVisible(findTestObject('Object Repository/Product Page/lnk_Logout'), 10)
        WebUI.click(findTestObject('Object Repository/Product Page/lnk_Logout'))
        WebUI.waitForElementVisible(findTestObject('Object Repository/Login Page/txt_Username'), 10)
        KeywordUtil.logInfo("Logout berhasil")
    }
}
