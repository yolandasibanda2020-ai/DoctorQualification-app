package repositories
import model.Doctor

class DoctorRepository {

    private val doctors = mutableListOf<Doctor>()

    fun add(doctor: Doctor) {
        doctors.add(doctor)
    }

    fun getAll(): List<Doctor> {
        return doctors.toList()
    }

    fun findById(id: Int): Doctor? {
        return doctors.find { it.id == id }
    }

    fun update(updatedDoctor: Doctor): Boolean {
        val index = doctors.indexOfFirst { it.id == updatedDoctor.id }

        if (index == -1) return false

        doctors[index] = updatedDoctor
        return true
    }

    fun delete(id: Int): Boolean {
        return doctors.removeIf { it.id == id }
    }
}
