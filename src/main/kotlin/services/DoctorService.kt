package services
import model.Doctor
import repositories.DoctorRepository
import repositories.QualificationRepository


class DoctorService(
    private val doctorRepository: DoctorRepository,
    private val qualificationRepository: QualificationRepository
) {

    fun addDoctor(doctor: Doctor): Boolean {
        if (doctorRepository.findById(doctor.id) != null) {
            return false
        }

        if (doctor.name.isBlank() ||
            doctor.speciality.isBlank() ||
            doctor.email.isBlank()
        ) {
            return false
        }

        doctorRepository.add(doctor)
        return true
    }

    fun getAllDoctors(): List<Doctor> {
        return doctorRepository.getAll()
    }

    fun findDoctor(id: Int): Doctor? {
        return doctorRepository.findById(id)
    }

    fun updateDoctor(doctor: Doctor): Boolean {
        if (doctor.name.isBlank() ||
            doctor.speciality.isBlank() ||
            doctor.email.isBlank()
        ) {
            return false
        }

        return doctorRepository.update(doctor)
    }

    fun deleteDoctor(id: Int): Boolean {
        val doctor = doctorRepository.findById(id)
            ?: return false

        qualificationRepository.deleteByDoctorId(doctor.id)
        doctorRepository.delete(id)

        return true
    }
}
