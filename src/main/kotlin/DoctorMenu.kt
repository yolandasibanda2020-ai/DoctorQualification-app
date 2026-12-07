package ie.setu

import services.DoctorService
import model.Doctor

class DoctorMenu(
    private val doctorService: DoctorService
) {

    fun showMenu() {
        var running = true

        while (running) {
            println("\n===== DOCTOR=====")
            println("1. Add Doctor")
            println("2. View All Doctors")
            println("3. Find Doctor")
            println("4. Update Doctor")
            println("5. Delete Doctor")
            println("0. Back to Main Menu")
            print("Choose an option: ")

            when (readlnOrNull()?.trim()) {
                "1" -> addDoctor()
                "2" -> viewDoctors()
                "3" -> findDoctor()
                "4" -> updateDoctor()
                "5" -> deleteDoctor()
                "0" -> running = false
                else -> println("Invalid option. Try again.")
            }
        }
    }

    private fun addDoctor() {
        println("\n--- Add Doctor ---")

        val id = readInt("Enter doctor ID: ") ?: return

        print("Enter doctor's name: ")
        val name = readlnOrNull()?.trim().orEmpty()

        print("Enter speciality: ")
        val speciality = readlnOrNull()?.trim().orEmpty()

        print("Enter email: ")
        val email = readlnOrNull()?.trim().orEmpty()

        val doctor = Doctor(id, name, speciality, email)

        if (doctorService.addDoctor(doctor)) {
            println("Doctor added successfully!")
        } else {
            println("Could not add doctor. Check the details and ID.")
        }
    }

    private fun viewDoctors() {
        println("\n--- All Doctors ---")

        val doctors = doctorService.getAllDoctors()

        if (doctors.isEmpty()) {
            println("No doctors found.")
            return
        }

        doctors.forEach { doctor ->
            println(
                "ID: ${doctor.id} | Name: ${doctor.name} | " +
                        "Speciality: ${doctor.speciality} | Email: ${doctor.email}"
            )
        }
    }

    private fun findDoctor() {
        val id = readInt("Enter doctor ID to find: ") ?: return

        val doctor = doctorService.findDoctor(id)

        if (doctor == null) {
            println("Doctor not found.")
        } else {
            println("ID: ${doctor.id}")
            println("Name: ${doctor.name}")
            println("Speciality: ${doctor.speciality}")
            println("Email: ${doctor.email}")
        }
    }

    private fun updateDoctor() {
        val id = readInt("Enter doctor ID to update: ") ?: return

        val existingDoctor = doctorService.findDoctor(id)

        if (existingDoctor == null) {
            println("Doctor not found.")
            return
        }

        print("Enter new name: ")
        val name = readlnOrNull()?.trim().orEmpty()

        print("Enter new speciality: ")
        val speciality = readlnOrNull()?.trim().orEmpty()

        print("Enter new email: ")
        val email = readlnOrNull()?.trim().orEmpty()

        val updatedDoctor = Doctor(id, name, speciality, email)

        if (doctorService.updateDoctor(updatedDoctor)) {
            println("Doctor updated successfully!")
        } else {
            println("Could not update doctor. Check the details.")
        }
    }

    private fun deleteDoctor() {
        val id = readInt("Enter doctor ID to delete: ") ?: return

        if (doctorService.deleteDoctor(id)) {
            println("Doctor deleted successfully!")
        } else {
            println("Doctor not found.")
        }
    }

    private fun readInt(prompt: String): Int? {
        print(prompt)
        val value = readlnOrNull()?.trim()?.toIntOrNull()

        if (value == null || value <= 0) {
            println("Please enter a valid positive number.")
            return null
        }

        return value
    }
}
