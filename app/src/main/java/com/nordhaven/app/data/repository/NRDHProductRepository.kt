package com.nordhaven.app.data.repository

import com.nordhaven.app.data.model.Product
import com.nordhaven.app.data.model.ProductCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class NRDHProductRepository {
    private val products: List<Product> = listOf(
        Product(
            id = 1,
            title = "Fjord Open Shelving Unit",
            description = "Wall-mounted walnut veneer shelf with three open tiers and brushed brass bracket hardware. 120 cm wide, 90 cm tall. Includes cable management cutouts and all wall fixings. Suits both modern and traditional interiors.",
            category = ProductCategory.FURNITURE,
            price = 485.00,
            imageUrl = "https://images.pexels.com/photos/1090638/pexels-photo-1090638.jpeg"
        ),
        Product(
            id = 2,
            title = "Haven Lounge Chair",
            description = "Deep-seated armchair with solid ash frame and removable boucle cushions. Dimensions: 76×82×80 cm. Cushion covers are machine-washable. Tapered legs in a light natural oil finish. Delivered fully assembled.",
            category = ProductCategory.FURNITURE,
            price = 895.00,
            imageUrl = "https://images.pexels.com/photos/1648776/pexels-photo-1648776.jpeg"
        ),
        Product(
            id = 3,
            title = "Cast Iron Casserole 24cm",
            description = "Enamelled cast iron casserole with a tight-fitting lid that seals in moisture and flavour. Oven-safe to 260°C. Compatible with all hob types including induction. 4.5 litre capacity. Retains heat for up to 45 minutes after cooking.",
            category = ProductCategory.KITCHEN,
            price = 189.00,
            imageUrl = "https://images.pexels.com/photos/6996094/pexels-photo-6996094.jpeg"
        ),
        Product(
            id = 4,
            title = "Copper Kitchen Tool Set",
            description = "Six-piece copper-plated kitchen tool set: ladle, spatula, slotted spoon, tongs, whisk, and pasta fork. Heat-resistant stainless steel core. Hanging loop on each piece. Presented in a kraft gift box.",
            category = ProductCategory.KITCHEN,
            price = 129.00,
            imageUrl = "https://images.pexels.com/photos/4226806/pexels-photo-4226806.jpeg"
        ),
        Product(
            id = 5,
            title = "Storm Linen Duvet Set",
            description = "100% stonewashed linen duvet cover and two shams in a muted storm blue. Duvet size 200×220 cm. Button fastening with interior corner ties to keep the insert in place. Gets noticeably softer with every wash.",
            category = ProductCategory.BEDDING,
            price = 225.00,
            imageUrl = "https://images.pexels.com/photos/1669754/pexels-photo-1669754.jpeg"
        ),
        Product(
            id = 6,
            title = "Alpine Goose Down Pillow",
            description = "Premium goose down pillow with a 500-thread-count Egyptian cotton cover. Medium-firm support ideal for side and back sleepers. Hypoallergenic-treated fill. 50×75 cm. Supplied in a cloth storage bag.",
            category = ProductCategory.BEDDING,
            price = 145.00,
            imageUrl = "https://images.pexels.com/photos/6284236/pexels-photo-6284236.jpeg"
        ),
        Product(
            id = 7,
            title = "Rattan Arc Floor Lamp",
            description = "Natural rattan arc lamp with an adjustable arm reaching up to 1.8 m. Hemp drum shade diffuses a warm amber glow. E27 fitting for standard LED bulbs. Integrated foot dimmer switch included. Woven base for stability.",
            category = ProductCategory.LIGHTING,
            price = 275.00,
            imageUrl = "https://images.pexels.com/photos/1148955/pexels-photo-1148955.jpeg"
        ),
        Product(
            id = 8,
            title = "Matte Black Wall Sconce",
            description = "Adjustable single-arm wall lamp with a plug-in fabric cord in matching matte black. Directional frosted glass shade for glare-free reading light. No hardwiring required — simply plug in and position. Perfect for bedroom or study.",
            category = ProductCategory.LIGHTING,
            price = 119.00,
            imageUrl = "https://images.pexels.com/photos/1560932/pexels-photo-1560932.jpeg"
        ),
        Product(
            id = 9,
            title = "Precision Gooseneck Kettle",
            description = "Brushed stainless steel gooseneck kettle with a precision pour spout for pour-over coffee and loose-leaf tea. Variable temperature control from 60–100°C. 60-minute keep-warm function. 1.2 litre capacity. BPA-free.",
            category = ProductCategory.APPLIANCES,
            price = 89.00,
            imageUrl = "https://images.pexels.com/photos/6243571/pexels-photo-6243571.jpeg"
        ),
        Product(
            id = 10,
            title = "Cordless Hand Vacuum",
            description = "Lightweight cordless handheld vacuum with HEPA filtration and a 25-minute runtime on a full charge. Converts to a crevice tool for awkward spaces. Ideal for upholstery, stairs, and car interiors. Full charge in 3 hours.",
            category = ProductCategory.APPLIANCES,
            price = 175.00,
            imageUrl = "https://images.pexels.com/photos/5591587/pexels-photo-5591587.jpeg"
        ),
        Product(
            id = 11,
            title = "Dried Pampas Trio",
            description = "Curated set of three dried pampas plumes in natural cream, blush, and bleached white. Each stem stands 80–100 cm tall. No water needed — lasts for years indoors. Packaged in a reusable linen sleeve.",
            category = ProductCategory.DECOR,
            price = 55.00,
            imageUrl = "https://images.pexels.com/photos/6045028/pexels-photo-6045028.jpeg"
        ),
        Product(
            id = 12,
            title = "Handcrafted Teak Tray",
            description = "Solid teak serving and display tray with carved cut-out handles. 40×25 cm. Finished with food-safe teak oil that deepens the grain. Ideal for coffee table styling, breakfast in bed, or as an organiser on a console.",
            category = ProductCategory.DECOR,
            price = 79.00,
            imageUrl = "https://images.pexels.com/photos/6044201/pexels-photo-6044201.jpeg"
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
