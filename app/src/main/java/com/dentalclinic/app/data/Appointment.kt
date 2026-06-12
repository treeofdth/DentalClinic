package com.dentalclinic.app.data

data class Appointment(
    val id: Int,
    val doctorName: String,
    val doctorSpecialty: String,
    val doctorInitials: String,
    val doctorColor: Int,
    val date: String,
    val time: String,
    val service: String,
    val status: AppointmentStatus
)

enum class AppointmentStatus {
    CONFIRMED,
    PENDING,
    CANCELLED,
    COMPLETED
}

object AppointmentRepository {
    fun getUpcomingAppointments(): List<Appointment> = listOf(
        Appointment(
            1, "Dr. Sarah Johnson", "Orthodontist", "SJ",
            0xFF8B5CF6.toInt(), "Tomorrow", "10:00 AM",
            "Consultation", AppointmentStatus.CONFIRMED
        ),
        Appointment(
            2, "Dr. Michael Chen", "Endodontist", "MC",
            0xFF06B6D4.toInt(), "Mon, 17 Jun", "2:30 PM",
            "Root Canal", AppointmentStatus.PENDING
        ),
        Appointment(
            3, "Dr. Emily Rodriguez", "Cosmetic Dentist", "ER",
            0xFFEC4899.toInt(), "Wed, 19 Jun", "11:00 AM",
            "Teeth Whitening", AppointmentStatus.CONFIRMED
        ),
        Appointment(
            4, "Dr. David Kim", "Oral Surgeon", "DK",
            0xFF10B981.toInt(), "Fri, 21 Jun", "9:00 AM",
            "Implant Consultation", AppointmentStatus.PENDING
        )
    )

    fun getPastAppointments(): List<Appointment> = listOf(
        Appointment(
            5, "Dr. Lisa Thompson", "Pediatric Dentist", "LT",
            0xFFF59E0B.toInt(), "Mon, 3 Jun", "3:00 PM",
            "Cleaning", AppointmentStatus.COMPLETED
        ),
        Appointment(
            6, "Dr. Sarah Johnson", "Orthodontist", "SJ",
            0xFF8B5CF6.toInt(), "Fri, 31 May", "11:00 AM",
            "Braces Adjustment", AppointmentStatus.COMPLETED
        )
    )
}