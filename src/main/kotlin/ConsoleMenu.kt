package ie.setu
import services.DoctorService
import services.QualificationService
import services.FilterService
import services.ReportService
import services.SearchService

class ConsoleMenu(
    private val doctorService: DoctorService,
    private val qualificationService: QualificationService,
    private val searchService: SearchService,
    private val filterService: FilterService,
    private val reportService: ReportService
) {

    fun start() {
        var running = true

        while (running) {
            println("\n================================")
            println("     DOCTOR MANAGEMENT SYSTEM")
            println("================================")
            println("1. Manage Doctors")
            println("2. Manage Qualifications")
            println("3. Reports")
            println("4. Search")
            println("5. Filter")
            println("0. Exit")
            println("================================")
            print("Please select an option: ")

            when (readlnOrNull()?.trim()) {
                "1" -> DoctorMenu(doctorService).showMenu()
                "2" -> QualificationMenu(qualificationService).showMenu()
                "3" -> ReportMenu(reportService).showMenu()
                "4" -> SearchMenu(searchService).showMenu()
                "5" -> FilterMenu(filterService).showMenu()

                "0" -> {
                    println("Thank you for using the system!")
                    running = false
                }

                else -> println("Invalid option. Please try again.")
            }
        }
    }
}