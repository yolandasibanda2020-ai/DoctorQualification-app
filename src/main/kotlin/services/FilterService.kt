package services

import model.Doctor
import model.Qualification
import repositories.DoctorRepository
import repositories.QualificationRepository

class FilterService(
    private val doctorRepository: DoctorRepository,
    private val qualificationRepository: QualificationRepository
) {

    fun filterDoctorsBySpeciality(speciality: String): List<Doctor> {
        if (speciality.isBlank()) return emptyList()

        return doctorRepository.getAll().filter {
            it.speciality.equals(speciality, ignoreCase = true)
        }
    }

    fun filterQualificationsByLevel(level: String): List<Qualification> {
        if (level.isBlank()) return emptyList()

        return qualificationRepository.getAll().filter {
            it.level.equals(level, ignoreCase = true)
        }
    }

    fun filterQualificationsBySpecialism(
        specialism: String
    ): List<Qualification> {
        if (specialism.isBlank()) return emptyList()

        return qualificationRepository.getAll().filter {
            it.specialism.equals(specialism, ignoreCase = true)
        }
    }

    fun filterQualificationsByCost(
        minimum: Double,
        maximum: Double
    ): List<Qualification> {

        if (!minimum.isFinite() || !maximum.isFinite() ||
            minimum < 0 || maximum < minimum
        ) {
            return emptyList()
        }

        return qualificationRepository.getAll().filter {
            it.cost in minimum..maximum
        }
    }
}
