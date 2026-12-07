package services
import repositories.QualificationRepository
import repositories.DoctorRepository
import model.Qualification

class QualificationService(
    private val qualificationRepository: QualificationRepository,
    private val doctorRepository: DoctorRepository
) {

    fun addQualification(qualification: Qualification): Boolean {

        if (qualificationRepository.findById(qualification.id) != null) {
            return false
        }
        if (qualification.level.isBlank() ||
            qualification.specialism.isBlank() ||
            qualification.cost < 0
        ) {
            return false
        }


        if (doctorRepository.findById(qualification.doctorId) == null) {
            return false
        }

        qualificationRepository.add(qualification)
        return true
    }

    fun getAllQualifications(): List<Qualification> {
        return qualificationRepository.getAll()
    }

    fun findQualification(id: Int): Qualification? {
        return qualificationRepository.findById(id)
    }

    fun getQualificationsByDoctor(doctorId: Int): List<Qualification> {
        return qualificationRepository.findByDoctorId(doctorId)
    }
    fun updateQualification(qualification: Qualification): Boolean {

        if (qualification.level.isBlank() ||
            qualification.specialism.isBlank()
        ) {
            return false
        }


        if (doctorRepository.findById(qualification.doctorId) == null) {
            return false
        }

        return qualificationRepository.update(qualification)
    }

    fun deleteQualification(id: Int): Boolean {
        return qualificationRepository.delete(id)
    }
}