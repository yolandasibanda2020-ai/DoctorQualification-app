package ie.setu
import model.Qualification
import services.QualificationService

class QualificationMenu(
    private val qualificationService: QualificationService
) {

    fun showMenu() {
        var running = true

        while (running) {
            println("\n===== QUALIFICATION =====")
            println("1. Add Qualification")
            println("2. View All Qualifications")
            println("3. Find Qualification")
            println("4. View Qualifications By Doctor")
            println("5. Update Qualification")
            println("6. Delete Qualification")
            println("0. Back to Main Menu")
            print("Choose an option: ")

            when (readlnOrNull()?.trim()) {
                "1" -> addQualification()
                "2" -> viewQualifications()
                "3" -> findQualification()
                "4" -> viewByDoctor()
                "5" -> updateQualification()
                "6" -> deleteQualification()
                "0" -> running = false
                else -> println("Invalid option. Try again.")
            }
        }
    }

    private fun addQualification() {
        println("\n--- Add Qualification ---")

        val id = readInt("Enter qualification ID: ") ?: return

        print("Enter qualification level: ")
        val level = readlnOrNull()?.trim().orEmpty()

        val cost = readDouble("Enter qualification cost: ") ?: return

        print("Enter specialism: ")
        val specialism = readlnOrNull()?.trim().orEmpty()

        val doctorId = readInt("Enter associated doctor ID: ") ?: return

        val qualification = Qualification(
            id, level, cost, specialism, doctorId
        )

        if (qualificationService.addQualification(qualification)) {
            println("Qualification added successfully!")
        } else {
            println("Could not add qualification. Check the details and doctor ID.")
        }
    }

    private fun viewQualifications() {
        println("\n--- All Qualifications ---")

        val qualifications = qualificationService.getAllQualifications()

        if (qualifications.isEmpty()) {
            println("No qualifications found.")
            return
        }

        qualifications.forEach { displayQualification(it) }
    }

    private fun findQualification() {
        val id = readInt("Enter qualification ID: ") ?: return

        val qualification = qualificationService.findQualification(id)

        if (qualification == null) {
            println("Qualification not found.")
        } else {
            displayQualification(qualification)
        }
    }

    private fun viewByDoctor() {
        val doctorId = readInt("Enter doctor ID: ") ?: return

        val qualifications =
            qualificationService.getQualificationsByDoctor(doctorId)

        if (qualifications.isEmpty()) {
            println("No qualifications found for this doctor.")
            return
        }

        qualifications.forEach { displayQualification(it) }
    }

    private fun updateQualification() {
        val id = readInt("Enter qualification ID to update: ") ?: return

        val existing = qualificationService.findQualification(id)

        if (existing == null) {
            println("Qualification not found.")
            return
        }

        print("Enter new level: ")
        val level = readlnOrNull()?.trim().orEmpty()

        val cost = readDouble("Enter new cost: ") ?: return

        print("Enter new specialism: ")
        val specialism = readlnOrNull()?.trim().orEmpty()

        val doctorId = readInt("Enter new doctor ID: ") ?: return

        val updated = Qualification(
            id, level, cost, specialism, doctorId
        )

        if (qualificationService.updateQualification(updated)) {
            println("Qualification updated successfully!")
        } else {
            println("Could not update qualification. Check the details.")
        }
    }

    private fun deleteQualification() {
        val id = readInt("Enter qualification ID to delete: ") ?: return

        if (qualificationService.deleteQualification(id)) {
            println("Qualification deleted successfully!")
        } else {
            println("Qualification not found.")
        }
    }

    private fun displayQualification(qualification: Qualification) {
        println(
            "ID: ${qualification.id} | " +
                    "Level: ${qualification.level} | " +
                    "Cost: ${qualification.cost} | " +
                    "Specialism: ${qualification.specialism} | " +
                    "Doctor ID: ${qualification.doctorId}"
        )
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

    private fun readDouble(prompt: String): Double? {
        print(prompt)
        val value = readlnOrNull()?.trim()?.toDoubleOrNull()

        if (value == null || !value.isFinite() || value < 0) {
            println("Please enter a valid non-negative cost.")
            return null
        }

        return value
    }
}
