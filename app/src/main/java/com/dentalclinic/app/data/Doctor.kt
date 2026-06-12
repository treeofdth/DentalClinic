package com.dentalclinic.app.data

data class Doctor(
    val id: Int,
    val name: String,
    val specialty: String,
    val experience: Int,         // years
    val rating: Float,
    val reviewCount: Int,
    val avatarInitials: String,  // первые буквы имени для аватара-заглушки
    val avatarColor: Int,        // цвет фона аватара (android color res)
    val isAvailable: Boolean = true
)

object DoctorRepository {
    fun getDoctors(): List<Doctor> = listOf(
        Doctor(1, "Dr. Sarah Johnson",   "Orthodontist",       9,  4.9f, 312, "SJ", 0xFF8B5CF6.toInt()),
        Doctor(2, "Dr. Michael Chen",    "Endodontist",        12, 4.8f, 245, "MC", 0xFF06B6D4.toInt()),
        Doctor(3, "Dr. Emily Rodriguez", "Cosmetic Dentist",   7,  4.7f, 189, "ER", 0xFFEC4899.toInt()),
        Doctor(4, "Dr. David Kim",       "Oral Surgeon",       15, 4.9f, 421, "DK", 0xFF10B981.toInt()),
        Doctor(5, "Dr. Lisa Thompson",   "Pediatric Dentist",  6,  4.8f, 267, "LT", 0xFFF59E0B.toInt()),
        Doctor(6, "Dr. James Wilson",    "Periodontist",       11, 4.7f, 198, "JW", 0xFFEF4444.toInt())
    )
}