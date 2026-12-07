package repositories
import model.Qualification

class QualificationRepository {

    private val qualifications = mutableListOf<Qualification>()

    fun add(qualification: Qualification) {
        qualifications.add(qualification)
    }

    fun getAll(): List<Qualification> {
        return qualifications.toList()
    }

    fun findById(id: Int): Qualification? {
        return qualifications.find { it.id == id }
    }

    fun findByDoctorId(doctorId: Int): List<Qualification> {
        return qualifications.filter { it.doctorId == doctorId }
    }

    fun update(updatedQualification: Qualification): Boolean {
        val index = qualifications.indexOfFirst {
            it.id == updatedQualification.id
        }

        if (index == -1) return false

        qualifications[index] = updatedQualification
        return true
    }

    fun delete(id: Int): Boolean {
        return qualifications.removeIf { it.id == id }
    }

    fun deleteByDoctorId(doctorId: Int) {
        qualifications.removeIf { it.doctorId == doctorId }
    }
}
