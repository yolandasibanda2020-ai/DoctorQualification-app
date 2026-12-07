package ie.setu
import repositories.DoctorRepository
import repositories.QualificationRepository
import services.QualificationService
import services.DoctorService
import services.SearchService
import services.FilterService
import services.ReportService



fun main() {

    // Repositories
    val doctorRepository = DoctorRepository()
    val qualificationRepository = QualificationRepository()

    // Core services
    val doctorService = DoctorService(
        doctorRepository,
        qualificationRepository
    )

    val qualificationService = QualificationService(
        qualificationRepository,
        doctorRepository
    )

    // Additional services
    val searchService = SearchService(
        doctorRepository,
        qualificationRepository
    )

    val filterService = FilterService(
        doctorRepository,
        qualificationRepository
    )

    val reportService = ReportService(
        doctorRepository,
        qualificationRepository
    )

    // Start application
    val menu = ConsoleMenu(
        doctorService,
        qualificationService,
        searchService,
        filterService,
        reportService
    )

    menu.start()
}








