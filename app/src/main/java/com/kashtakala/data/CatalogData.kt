package com.kashtakala.data

import com.kashtakala.R
import com.kashtakala.data.model.DesignItem

/**
 * Simulated pre-loaded design catalog data.
 * In a real app these could come from a remote API or bundled assets.
 */
object CatalogData {

    val woodTypes = listOf("Teak", "Rosewood", "Plywood", "MDF", "Sheesham", "Pine")

    // Cost per square foot in INR (approximate)
    val woodCostMap = mapOf(
        "Teak"      to 180.0,
        "Rosewood"  to 220.0,
        "Plywood"   to 60.0,
        "MDF"       to 45.0,
        "Sheesham"  to 150.0,
        "Pine"      to 90.0
    )

    val designs: MutableList<DesignItem> = mutableListOf(
        // ── SOFAS ──────────────────────────────────────────────────────────────
        DesignItem(
            id = 1,
            name = "Royal 3-Seater Sofa",
            category = "Sofa",
            description = "A classic 3-seater sofa with carved wooden arms and premium cushioning. Perfect for living rooms.",
            imageResId = R.drawable.ic_sofa_1,
            woodTypes = listOf("Teak", "Sheesham"),
            baseWidthFt = 7.0, baseHeightFt = 3.5, baseDepthFt = 3.0
        ),
        DesignItem(
            id = 2,
            name = "Modern L-Shape Sofa",
            category = "Sofa",
            description = "Contemporary L-shaped sectional sofa ideal for spacious living areas.",
            imageResId = R.drawable.ic_sofa_2,
            woodTypes = listOf("Plywood", "MDF"),
            baseWidthFt = 10.0, baseHeightFt = 3.0, baseDepthFt = 3.5
        ),
        DesignItem(
            id = 3,
            name = "Compact 2-Seater Sofa",
            category = "Sofa",
            description = "Space-saving 2-seater sofa with clean lines, great for small apartments.",
            imageResId = R.drawable.ic_sofa_3,
            woodTypes = listOf("Pine", "Plywood"),
            baseWidthFt = 5.0, baseHeightFt = 3.0, baseDepthFt = 2.5
        ),

        // ── BEDS ───────────────────────────────────────────────────────────────
        DesignItem(
            id = 4,
            name = "King Size Platform Bed",
            category = "Bed",
            description = "Solid wood king-size platform bed with storage drawers underneath.",
            imageResId = R.drawable.ic_bed_1,
            woodTypes = listOf("Teak", "Rosewood"),
            baseWidthFt = 6.5, baseHeightFt = 1.5, baseDepthFt = 7.0
        ),
        DesignItem(
            id = 5,
            name = "Queen Bed with Headboard",
            category = "Bed",
            description = "Elegant queen bed featuring a tall carved headboard and side tables.",
            imageResId = R.drawable.ic_bed_2,
            woodTypes = listOf("Sheesham", "Teak"),
            baseWidthFt = 5.5, baseHeightFt = 4.5, baseDepthFt = 6.5
        ),
        DesignItem(
            id = 6,
            name = "Bunk Bed (Double)",
            category = "Bed",
            description = "Space-efficient double bunk bed with safety rails, ideal for kids' rooms.",
            imageResId = R.drawable.ic_bed_3,
            woodTypes = listOf("Pine", "Plywood"),
            baseWidthFt = 3.5, baseHeightFt = 6.0, baseDepthFt = 6.5
        ),

        // ── CABINETS ───────────────────────────────────────────────────────────
        DesignItem(
            id = 7,
            name = "4-Door Wardrobe",
            category = "Cabinet",
            description = "Full-length 4-door wardrobe with mirror panels and internal shelving.",
            imageResId = R.drawable.ic_cabinet_1,
            woodTypes = listOf("Plywood", "MDF"),
            baseWidthFt = 8.0, baseHeightFt = 7.5, baseDepthFt = 2.0
        ),
        DesignItem(
            id = 8,
            name = "Kitchen Cabinet Set",
            category = "Cabinet",
            description = "Modular kitchen cabinet set with upper and lower units, soft-close hinges.",
            imageResId = R.drawable.ic_cabinet_2,
            woodTypes = listOf("MDF", "Plywood"),
            baseWidthFt = 10.0, baseHeightFt = 7.0, baseDepthFt = 2.0
        ),
        DesignItem(
            id = 9,
            name = "TV Unit Cabinet",
            category = "Cabinet",
            description = "Wall-mounted TV unit with open shelves and closed storage compartments.",
            imageResId = R.drawable.ic_cabinet_3,
            woodTypes = listOf("MDF", "Plywood"),
            baseWidthFt = 6.0, baseHeightFt = 2.0, baseDepthFt = 1.5
        ),

        // ── TABLES ─────────────────────────────────────────────────────────────
        DesignItem(
            id = 10,
            name = "Dining Table (6-Seater)",
            category = "Table",
            description = "Solid teak 6-seater dining table with turned legs and smooth finish.",
            imageResId = R.drawable.ic_table_1,
            woodTypes = listOf("Teak", "Rosewood"),
            baseWidthFt = 5.0, baseHeightFt = 2.5, baseDepthFt = 3.0
        ),
        DesignItem(
            id = 11,
            name = "Study / Office Desk",
            category = "Table",
            description = "Spacious study desk with side drawers and cable management cutout.",
            imageResId = R.drawable.ic_table_2,
            woodTypes = listOf("Plywood", "MDF"),
            baseWidthFt = 4.0, baseHeightFt = 2.5, baseDepthFt = 2.0
        ),
        DesignItem(
            id = 12,
            name = "Centre Coffee Table",
            category = "Table",
            description = "Low-profile centre table with glass top and wooden frame.",
            imageResId = R.drawable.ic_table_3,
            woodTypes = listOf("Sheesham", "Teak"),
            baseWidthFt = 3.5, baseHeightFt = 1.5, baseDepthFt = 2.0
        ),

        // ── CHAIRS ─────────────────────────────────────────────────────────────
        DesignItem(
            id = 13,
            name = "Rocking Chair",
            category = "Chair",
            description = "Traditional rocking chair with cane back and cushioned seat.",
            imageResId = R.drawable.ic_chair_1,
            woodTypes = listOf("Teak", "Sheesham"),
            baseWidthFt = 2.5, baseHeightFt = 4.0, baseDepthFt = 3.0
        ),
        DesignItem(
            id = 14,
            name = "Dining Chair (Set of 4)",
            category = "Chair",
            description = "Matching set of 4 dining chairs with padded seats and straight backs.",
            imageResId = R.drawable.ic_chair_2,
            woodTypes = listOf("Teak", "Rosewood"),
            baseWidthFt = 1.5, baseHeightFt = 3.5, baseDepthFt = 1.5
        ),
        DesignItem(
            id = 15,
            name = "Folding Chair",
            category = "Chair",
            description = "Lightweight folding chair, easy to store, suitable for events.",
            imageResId = R.drawable.ic_chair_3,
            woodTypes = listOf("Pine", "Plywood"),
            baseWidthFt = 1.5, baseHeightFt = 3.0, baseDepthFt = 1.5
        )
    )

    val categories = listOf("All", "Sofa", "Bed", "Cabinet", "Table", "Chair")
}
