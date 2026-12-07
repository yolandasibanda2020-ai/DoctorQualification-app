package ie.setu

import services.FilterService

class FilterMenu(
    private val filterService: FilterService
) {

    fun showMenu() {
        var running = true

        while (running) {
            println("\n===== FILTER MENU =====")
            println("1. Filter Doctors by Speciality")
            println("2. Filter Qualifications by Level")
            println("3. Filter Qualifications by Specialism")
            println("4. Filter Qualifications by Cost")
            println("0. Back")
            print("Choose an option: ")

            when (readlnOrNull()?.trim()) {
                "1" -> filterDoctors()
                "2" -> filterByLevel()
                "3" -> filterBySpecialism()
                "4" -> filterByCost()
                "0" -> running = false
                else -> println("Invalid option.")
            }
        }
    }

    private fun filterDoctors() {
        print("Enter speciality: ")
        val speciality = readlnOrNull()?.trim().orEmpty()

        val results = filterService.filterDoctorsBySpeciality(speciality)

        if (results.isEmpty()) {
            println("No doctors found.")
            return
        }

        results.forEach {
            println("${it.name} | ${it.speciality} | ${it.email}")
        }
    }

    private fun filterByLevel() {
        print("Enter qualification level: ")
        val level = readlnOrNull()?.trim().orEmpty()

        val results = filterService.filterQualificationsByLevel(level)

        displayQualifications(results)
    }

    private fun filterBySpecialism() {
        print("Enter specialism: ")
        val specialism = readlnOrNull()?.trim().orEmpty()

        val results =
            filterService.filterQualificationsBySpecialism(specialism)

        displayQualifications(results)
    }

    private fun filterByCost() {
        val minimum = readDouble("Minimum cost: ") ?: return
        val maximum = readDouble("Maximum cost: ") ?: return

        val results =
            filterService.filterQualificationsByCost(minimum, maximum)

        displayQualifications(results)
    }

    fun displayQualifications(
        qualifications: List<com.example.doctorqualification.models.Qualification>
    ) {
        if (qualifications.isEmpty()) {
            println("No matching qualifications found.")
            return
        }

        qualifications.forEach { qualification ->
            println(
                "ID: ${qualification.id} | " +
                        "Level: ${qualification.level} | " +
                        "Specialism: ${qualification.specialism} | " +
                        "Cost: €${qualification.cost}"
            )
        }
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
