package com.nordhaven.app.data.repository

import com.nordhaven.app.data.model.Product
import com.nordhaven.app.data.model.ProductCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class NRDHProductRepository {
    private val products: List<Product> = listOf(
        Product(
            id = 1,
            title = "Nordic Oak Dining Table",
            description = "Solid oak dining table with a minimalist Scandinavian design. Seats up to 6 people comfortably. Features a natural oil finish that enhances the wood grain while providing lasting protection.",
            category = ProductCategory.FURNITURE,
            price = 649.99,
            imageUrl = "https://i.pinimg.com/originals/4d/95/d0/4d95d03a7e6ea2d1de20d727b03c155f.jpg"
        ),
        Product(
            id = 2,
            title = "Linen Cloud Sofa",
            description = "Contemporary three-seater sofa upholstered in premium linen. Removable cushion covers for easy washing. Solid beech wood legs with a light walnut finish.",
            category = ProductCategory.FURNITURE,
            price = 1199.00,
            imageUrl = "https://cdn.shopify.com/s/files/1/0567/7655/6709/products/8838.jpg"
        ),
        Product(
            id = 3,
            title = "Ceramic Pour-Over Coffee Set",
            description = "Handcrafted ceramic pour-over coffee dripper with matching server and two cups. Matte white glaze with subtle texture. Includes stainless steel filter. Dishwasher safe.",
            category = ProductCategory.KITCHEN,
            price = 89.95,
            imageUrl = "https://img.alicdn.com/imgextra/i2/6000000000862/O1CN01BLFyXC1IEq6UCeJgI_!!6000000000862-0-tbvideo.jpg"
        ),
        Product(
            id = 4,
            title = "Marble & Acacia Cheese Board",
            description = "Elegant serving board featuring a polished marble slab inset into a solid acacia wood frame. Includes four stainless steel cheese knives. Perfect for entertaining.",
            category = ProductCategory.KITCHEN,
            price = 74.50,
            imageUrl = "https://s.alicdn.com/@sc04/kf/H492c20f5225a4d66930707b7d9fa0d8bs.jpg_720x720q50.jpg"
        ),
        Product(
            id = 5,
            title = "Organic Cotton Duvet Set",
            description = "GOTS-certified organic cotton duvet cover and two pillowcases in a 400-thread-count sateen weave. Pearlescent ivory finish. Button closure with interior ties. Machine washable.",
            category = ProductCategory.BEDDING,
            price = 189.00,
            imageUrl = "https://usmall.ru/image/831/69/57/4e745e693baa18975447c8b67c89c189.jpeg"
        ),
        Product(
            id = 6,
            title = "Knitted Wool Throw",
            description = "Chunky hand-knit throw blanket in merino wool blend. Generously sized at 130×170 cm. Available in natural oatmeal. Adds warmth and texture to any sofa or bed.",
            category = ProductCategory.BEDDING,
            price = 129.99,
            imageUrl = "https://i.pinimg.com/originals/94/05/93/9405934bc59d5e4761478b04582b5c76.jpg"
        ),
        Product(
            id = 7,
            title = "Brass Pendant Light",
            description = "Adjustable pendant light in brushed brass with a frosted glass globe shade. E27 fitting, compatible with dimmable LED bulbs. Cord length adjustable up to 2 metres.",
            category = ProductCategory.LIGHTING,
            price = 215.00,
            imageUrl = "https://www.ninelighting.com/media/product/82/image/2023/08/21/26d7d5bf79a879362f7b94f4ba477dec.jpg"
        ),
        Product(
            id = 8,
            title = "Concrete Table Lamp",
            description = "Industrial-style table lamp with a handcast concrete base and linen drum shade. USB charging port integrated into the base. Height 45 cm. Ideal for bedside or desk use.",
            category = ProductCategory.LIGHTING,
            price = 149.00,
            imageUrl = "https://www.ppspp.com/media/product/34/image/2023/04/15/58c332a7053afa4b1c286b1b9a09249a.jpg"
        ),
        Product(
            id = 9,
            title = "Smart Air Purifier Pro",
            description = "HEPA H13 air purifier covering up to 50 m². Four-stage filtration removes 99.97% of particles including dust, pollen and pet dander. Whisper-quiet sleep mode at 25 dB. App-controlled.",
            category = ProductCategory.APPLIANCES,
            price = 349.00,
            imageUrl = "https://tesztplussz.hu/wp-content/uploads/2024/10/purifier-38.jpg"
        ),
        Product(
            id = 10,
            title = "Stoneware Vase Set",
            description = "Set of three hand-thrown stoneware vases in graduating heights (15, 22, 30 cm). Textured matte exterior with a glossy interior glaze in warm sand tones. Watertight, food safe.",
            category = ProductCategory.DECOR,
            price = 69.00,
            imageUrl = "https://www.bellarose.cz/files/zbozi/44119.jpg"
        ),
        Product(
            id = 11,
            title = "Woven Jute Area Rug",
            description = "Handwoven natural jute rug, 160×230 cm. Herringbone pattern with a dual-tone natural and bleached finish. Non-slip latex backing included. Adds organic warmth to any room.",
            category = ProductCategory.DECOR,
            price = 245.00,
            imageUrl = "https://cdn.laredoute.com/products/5/0/f/50f6577dd789ec4f847ce0de53f2e49c.jpg"
        ),
        Product(
            id = 12,
            title = "Induction Hob 60cm",
            description = "Four-zone induction hob with boost function and 17 power levels per zone. Child safety lock and automatic pan detection. Residual heat indicators. Easy-clean black ceramic glass surface.",
            category = ProductCategory.APPLIANCES,
            price = 529.00,
            imageUrl = "https://media.signatureappliances.com.au/b/c/8/c/bc8cdf2f90856e37b7e8354dfaa8f4ef9c91635f_Asko_HID654GC_Cooktop_Hero_1.jpg"
        ),
    )

    fun observeById(id: Int): Flow<Product?> {
        val item = products.find { it.id == id }
        return flowOf(item)
    }

    fun getById(id: Int): Product? {
        return products.find { it.id == id }
    }

    fun observeAll(): Flow<List<Product>> {
        return flowOf(products)
    }
}
