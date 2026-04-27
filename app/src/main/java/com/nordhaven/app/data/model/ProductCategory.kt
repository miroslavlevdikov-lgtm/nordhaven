package com.nordhaven.app.data.model

import androidx.annotation.StringRes
import com.nordhaven.app.R

enum class ProductCategory(@field:StringRes val titleRes: Int) {
    FURNITURE(R.string.category_furniture),
    KITCHEN(R.string.category_kitchen),
    BEDDING(R.string.category_bedding),
    LIGHTING(R.string.category_lighting),
    APPLIANCES(R.string.category_appliances),
    DECOR(R.string.category_decor),
}
