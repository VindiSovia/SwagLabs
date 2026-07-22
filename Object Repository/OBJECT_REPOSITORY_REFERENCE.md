# Object Repository - Swag Labs

## Struktur Locator Semua Halaman

### LOGIN PAGE (`Object Repository/Login Page/`)

| Object Name       | CSS Selector            | XPath                              | Keterangan              |
|-------------------|-------------------------|------------------------------------|-------------------------|
| txt_Username      | `#user-name`            | `//input[@id='user-name']`         | Input username          |
| txt_Password      | `#password`             | `//input[@id='password']`          | Input password          |
| btn_Login         | `#login-button`         | `//input[@id='login-button']`      | Tombol Login            |
| lbl_ErrorMessage  | `[data-test="error"]`   | `//*[@data-test='error']`          | Pesan error login       |

### PRODUCT PAGE (`Object Repository/Product Page/`)

| Object Name          | CSS Selector                                   | Keterangan                     |
|----------------------|------------------------------------------------|--------------------------------|
| lbl_Products         | `.title`                                       | Label "Products" di header     |
| icon_Cart            | `.shopping_cart_link`                          | Icon keranjang belanja         |
| lbl_CartBadge        | `.shopping_cart_badge`                         | Badge jumlah item di cart      |
| icon_HamburgerMenu   | `#react-burger-menu-btn`                       | Menu hamburger (≡)             |
| lnk_Logout           | `#logout_sidebar_link`                         | Link logout di sidebar         |
| btn_AddBackpack      | `#add-to-cart-sauce-labs-backpack`             | Tombol Add Backpack            |
| btn_AddBikeLight     | `#add-to-cart-sauce-labs-bike-light`           | Tombol Add Bike Light          |
| btn_AddBoltTShirt    | `#add-to-cart-sauce-labs-bolt-t-shirt`         | Tombol Add Bolt T-Shirt        |
| btn_AddFleeceJacket  | `#add-to-cart-sauce-labs-fleece-jacket`        | Tombol Add Fleece Jacket       |
| drp_SortProducts     | `.product_sort_container`                      | Dropdown sort produk           |

### CART PAGE (`Object Repository/Cart Page/`)

| Object Name       | CSS Selector              | Keterangan                   |
|-------------------|---------------------------|------------------------------|
| lbl_YourCart      | `.title`                  | Label "Your Cart"            |
| btn_Checkout      | `#checkout`               | Tombol Checkout              |
| btn_ContinueShopping | `#continue-shopping`   | Tombol Continue Shopping     |
| lbl_CartItem      | `.cart_item`              | Item di dalam cart           |
| lbl_ItemName      | `.inventory_item_name`    | Nama item                    |
| lbl_ItemPrice     | `.inventory_item_price`   | Harga item                   |
| btn_RemoveItem    | `.cart_button`            | Tombol Remove item           |

### CHECKOUT PAGE (`Object Repository/Checkout Page/`)

| Object Name       | CSS Selector              | Keterangan                   |
|-------------------|---------------------------|------------------------------|
| txt_FirstName     | `#first-name`             | Input first name             |
| txt_LastName      | `#last-name`              | Input last name              |
| txt_ZipCode       | `#postal-code`            | Input zip/postal code        |
| btn_Continue      | `#continue`               | Tombol Continue              |
| btn_Cancel        | `#cancel`                 | Tombol Cancel                |
| lbl_ErrorMessage  | `[data-test="error"]`     | Pesan error checkout         |
| lbl_ItemTotal     | `.summary_subtotal_label` | Total harga item             |
| lbl_Tax           | `.summary_tax_label`      | Total pajak                  |
| lbl_Total         | `.summary_total_label`    | Total keseluruhan            |
| btn_Finish        | `#finish`                 | Tombol Finish                |

### CONFIRMATION PAGE (`Object Repository/Confirmation Page/`)

| Object Name          | CSS Selector                        | Keterangan                   |
|----------------------|-------------------------------------|------------------------------|
| lbl_CheckoutComplete | `.complete-header`                  | Label "Thank you for..."     |
| lbl_CompleteText     | `.complete-text`                    | Teks konfirmasi order        |
| btn_BackHome         | `#back-to-products`                 | Tombol Back Home             |
| icon_Checkmark       | `.pony_express`                     | Icon checkmark sukses        |
