package com.dentalclinic.app.data

data class DentalService(
    val id: Int,
    val name: String,
    val description: String,
    val duration: String,
    val priceFrom: String,
    val icon: String,       // emoji icon
    val gradientRes: Int    // drawable resource for gradient background
)

object ServiceRepository {
    fun getServices(): List<DentalService> = listOf(
        DentalService(
            1, "Teeth Whitening",
            "Professional whitening for a radiant, bright smile using the latest LED technology.",
            "60 min", "\$89",
            "✨", com.dentalclinic.app.R.drawable.card_gradient_cyan
        ),
        DentalService(
            2, "Dental Implants",
            "Permanent tooth replacement solution with titanium implants that look and feel natural.",
            "2-3 hrs", "\$1,200",
            "🦷", com.dentalclinic.app.R.drawable.card_gradient_purple
        ),
        DentalService(
            3, "Root Canal",
            "Pain-free treatment to save your natural tooth and eliminate infection.",
            "90 min", "\$450",
            "💉", com.dentalclinic.app.R.drawable.card_gradient_pink
        ),
        DentalService(
            4, "Orthodontics",
            "Braces and clear aligners to straighten teeth and improve your bite.",
            "Ongoing", "\$2,800",
            "😁", com.dentalclinic.app.R.drawable.card_gradient_cyan
        ),
        DentalService(
            5, "Teeth Cleaning",
            "Professional cleaning to remove plaque, tartar and polish your teeth.",
            "45 min", "\$85",
            "🌟", com.dentalclinic.app.R.drawable.card_gradient_purple
        ),
        DentalService(
            6, "Dental Veneers",
            "Porcelain veneers to transform your smile with a natural-looking finish.",
            "2 visits", "\$850",
            "💎", com.dentalclinic.app.R.drawable.card_gradient_pink
        )
    )
}