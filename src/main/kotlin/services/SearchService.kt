package services

import model.Doctor
import model.Qualification
import repositories.DoctorRepository
import repositories.QualificationRepository

class SearchService(
    private val doctorRepository: DoctorRepository,
    private val qualificationRepository: QualificationRepository
) {

    fun searchDoctors(query: String): List<Doctor> {
        if (query.isBlank()) return emptyList()

        return doctorRepository.getAll().filter {
            it.name.contains(query, ignoreCase = true) ||
                    it.speciality.contains(query, ignoreCase = true) ||
                    it.email.contains(query, ignoreCase = true)
        }
    }

    fun searchQualifications(query: String): List<Qualification> {
        return qualificationRepository.getAll().filter {
            it.level.contains(query, ignoreCase = true) ||
                    it.specialism.contains(query, ignoreCase = true)
        }
    }
}