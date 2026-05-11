package com.example.cupcakeapp.data

object DataSource {
    // Danh sách các hương vị bánh
    val flavors = listOf(
        "Vanilla",
        "Chocolate",
        "Red Velvet",
        "Salted Caramel",
        "Coffee"
    )

    // Số lượng bánh có sẵn để chọn
    val quantityOptions = listOf(
        Pair("1 Cupcake", 1),
        Pair("6 Cupcakes", 6),
        Pair("12 Cupcakes", 12),
        Pair("24 Cupcakes", 24),
        Pair("36 Cupcakes", 36),
        Pair("48 Cupcakes", 48)
    )
}
