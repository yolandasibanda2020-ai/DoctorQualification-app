
package ie.setu

import services.SearchService

class SearchMenu(
    private val searchService: SearchService
) {

    fun showMenu() {
        var running = true

        while (running) {
            println("\n===== SEARCH MENU =====")
            println("1. Search Doctors")
            println("2. Search Qualifications")
            println("0. Back")
            print("Choose an option: ")

            when (readlnOrNull()?.trim()) {
                "1" -> searchDoctors()
                "2" -> searchQualifications()
                "0" -> running = false
                else -> println("Invalid option.")
            }
        }
    }

    private fun searchDoctors() {
        print("Enter name, speciality or email: ")
        val query = readlnOrNull()?.trim().orEmpty()

        val results = searchService.searchDoctors(query)

        if (results.isEmpty()) {
            println("No doctors found.")
            return
        }

        results.forEach {
            println(
                "ID: ${it.id} | Name: ${it.name} | " +
                        "Speciality: ${it.speciality} | Email: ${it.email}"
            )
        }
    }

    private fun searchQualifications() {
        print("Enter qualification level or specialism: ")
        val query = readlnOrNull()?.trim().orEmpty()

        val results = searchService.searchQualifications(query)

        if (results.isEmpty()) {
            println("No qualifications found.")
            return
        }

        results.forEach {
            println(
                "ID: ${it.id} | Level: ${it.level} | " +
                        "Specialism: ${it.specialism} | Cost: €${it.cost}"
            )
        }
    }
}
