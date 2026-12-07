
package ie.setu

import services.ReportService

class ReportMenu(
    private val reportService: ReportService
) {

    fun showMenu() {
        var running = true

        while (running) {
            println("\n===== REPORT MENU =====")
            println("1. Doctor Report")
            println("2. Qualification Report")
            println("3. Qualifications Per Doctor")
            println("4. Total Qualification Cost")
            println("0. Back")
            print("Choose an option: ")

            when (readlnOrNull()?.trim()) {
                "1" -> println(reportService.doctorReport())
                "2" -> println(reportService.qualificationReport())
                "3" -> println(reportService.qualificationCountReport())
                "4" -> println(reportService.totalCostReport())
                "0" -> running = false
                else -> println("Invalid option.")
            }
        }
    }
}
