package services

import repositories.DoctorRepository
import repositories.QualificationRepository

class ReportService(
    private val doctorRepository: DoctorRepository,
    private val qualificationRepository: QualificationRepository
) {

    fun doctorReport(): String {
        val doctors = doctorRepository.getAll()

        if (doctors.isEmpty()) return "No doctors available."

        return buildString {
            appendLine("========== DOCTOR REPORT ==========")

            doctors.forEach {
                appendLine("ID: ${it.id}")
                appendLine("Name: ${it.name}")
                appendLine("Speciality: ${it.speciality}")
                appendLine("Email: ${it.email}")
                appendLine("-----------------------------------")
            }

            appendLine("Total doctors: ${doctors.size}")
        }
    }

    fun qualificationReport(): String {
        val qualifications = qualificationRepository.getAll()

        if (qualifications.isEmpty()) {
            return "No qualifications available."
        }

        return buildString {
            appendLine("====== QUALIFICATION REPORT ======")

            qualifications.forEach {
                appendLine("ID: ${it.id}")
                appendLine("Level: ${it.level}")
                appendLine("Specialism: ${it.specialism}")
                appendLine("Cost: €${"%.2f".format(it.cost)}")
                appendLine("Doctor ID: ${it.doctorId}")
                appendLine("-----------------------------------")
            }

            appendLine("Total qualifications: ${qualifications.size}")
        }
    }

    fun qualificationCountReport(): String {
        val doctors = doctorRepository.getAll()
        val qualifications = qualificationRepository.getAll()

        return buildString {
            appendLine("=== QUALIFICATIONS PER DOCTOR ===")

            doctors.forEach { doctor ->
                val count = qualifications.count {
                    it.doctorId == doctor.id
                }

                appendLine("${doctor.name}: $count qualification(s)")
            }
        }
    }

    fun totalCostReport(): String {
        val qualifications = qualificationRepository.getAll()

        val total = qualifications.sumOf { it.cost }

        return """
            ===== TOTAL QUALIFICATION COST =====
            Number of qualifications: ${qualifications.size}
            Total cost: €${"%.2f".format(total)}
        """.trimIndent()
    }
}
