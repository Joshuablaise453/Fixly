package com.electrohub.fixly.data.repository

import com.electrohub.fixly.core.ui.components.BookingStatus
import com.electrohub.fixly.core.ui.components.FaIcons
import com.electrohub.fixly.data.model.Booking
import com.electrohub.fixly.data.model.ChatMessage
import com.electrohub.fixly.data.model.FilterOptions
import com.electrohub.fixly.data.model.NotificationItem
import com.electrohub.fixly.data.model.ProviderAvailability
import com.electrohub.fixly.data.model.Quotation
import com.electrohub.fixly.data.model.QuotationStatus
import com.electrohub.fixly.data.model.Review
import com.electrohub.fixly.data.model.ServiceCategory
import com.electrohub.fixly.data.model.ServiceItem
import com.electrohub.fixly.data.model.ServiceProvider
import com.electrohub.fixly.data.model.SortOption
import com.electrohub.fixly.data.model.Technician
import com.electrohub.fixly.data.model.User
import com.electrohub.fixly.data.model.UserRole
import com.electrohub.fixly.data.model.VerificationDocument
import com.electrohub.fixly.data.model.VerificationStatus
import com.electrohub.fixly.data.model.VerificationSubmission
import com.electrohub.fixly.data.model.WalletTransaction
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

object MockDataRepository {

    private val _currentUserState = MutableStateFlow(
        User(
            id = "usr_001",
            fullName = "John Mwangi",
            email = "john.mwangi@example.com",
            phoneNumber = "+256 700 123 456",
            role = UserRole.CUSTOMER,
            isVerified = true,
            defaultAddress = "Plot 14 Kisementi, Kampala"
        )
    )
    val currentUserFlow: Flow<User> = _currentUserState.asStateFlow()

    fun updateCustomerProfile(name: String, email: String, phone: String, address: String) {
        _currentUserState.value = _currentUserState.value.copy(
            fullName = name,
            email = email,
            phoneNumber = phone,
            defaultAddress = address
        )
    }

    val currentUser: User get() = _currentUserState.value

    val availableLocations = listOf(
        "Kampala, Uganda",
        "Kisementi, Kampala",
        "Kololo, Kampala",
        "Ntinda, Kampala",
        "Nakawa, Kampala",
        "Entebbe, Uganda"
    )

    val timeSlots = listOf(
        "08:00 AM - 10:00 AM",
        "10:00 AM - 12:00 PM",
        "01:00 PM - 03:00 PM",
        "03:00 PM - 05:00 PM",
        "05:00 PM - 07:00 PM"
    )

    val categories = listOf(
        ServiceCategory("cat_1", "Plumbing", FaIcons.Plumbing, 42),
        ServiceCategory("cat_2", "Electrical", FaIcons.Electrical, 38),
        ServiceCategory("cat_3", "Mechanics", FaIcons.Mechanics, 29),
        ServiceCategory("cat_4", "Cleaning", FaIcons.Cleaning, 51),
        ServiceCategory("cat_5", "Repairs", FaIcons.Wrench, 24),
        ServiceCategory("cat_6", "More", FaIcons.Dashboard, 15)
    )

    private val _providersState = MutableStateFlow(
        listOf(
            ServiceProvider(
                id = "prov_1",
                name = "Bright Plumbing Solutions",
                businessName = "Bright Plumbing Ltd",
                categoryId = "cat_1",
                categoryName = "Plumbing",
                rating = 4.8,
                reviewCount = 304,
                isVerified = true,
                verificationStatus = VerificationStatus.VERIFIED,
                distanceKm = 1.2,
                startingPriceUGX = 50000,
                phone = "+256 701 234 567",
                address = "Kisementi, Kampala",
                aboutText = "Professional and reliable plumbing services for homes and businesses in Kampala. Fast, clean and affordable.",
                availability = ProviderAvailability.AVAILABLE_TODAY,
                workingHours = "Mon - Sat: 8:00 AM - 6:00 PM",
                serviceArea = "Kisementi, Kololo, Kamwokya, Kampala Central",
                portfolioImages = listOf(
                    "Residential Pipe Repair - Kololo",
                    "Water Tank Installation - Kisementi",
                    "Bathroom Drainage Overhaul - Ntinda"
                ),
                reviews = listOf(
                    Review("r1", "David K.", 5.0, "Fixed my leaking kitchen tap in Kisementi within 30 minutes. Extremely neat work!", "22 May 2025"),
                    Review("r2", "Sarah N.", 4.5, "Punctual plumber and transparent pricing in UGX. Highly recommended.", "18 May 2025")
                ),
                nationalIdNumber = "CM90812345678A",
                businessRegNumber = "UG-BUS-2023-8891",
                services = listOf(
                    ServiceItem("srv_1", "Leak Repair", "Fix leaking pipes, taps, and toilets", 30000),
                    ServiceItem("srv_2", "Pipe Installation", "New water or drainage pipe fittings", 70000),
                    ServiceItem("srv_3", "Drain Cleaning", "Unclogging kitchen and bathroom drains", 50000)
                ),
                technicians = listOf(
                    Technician("tech_1", "Moses Ouma", "+256 771 112 233", "Lead Master Plumber", 18, true),
                    Technician("tech_2", "Isaac Kateregga", "+256 772 223 344", "Pipe Fitting Specialist", 12, true)
                )
            ),
            ServiceProvider(
                id = "prov_2",
                name = "Riverside Plumbing",
                businessName = "Riverside Engineering",
                categoryId = "cat_1",
                categoryName = "Plumbing",
                rating = 4.6,
                reviewCount = 182,
                isVerified = true,
                verificationStatus = VerificationStatus.VERIFIED,
                distanceKm = 2.5,
                startingPriceUGX = 45000,
                phone = "+256 702 345 678",
                address = "Nakawa, Kampala",
                aboutText = "Certified residential and commercial plumbing solutions with over 8 years experience in Kampala.",
                availability = ProviderAvailability.AVAILABLE_TODAY,
                workingHours = "Mon - Sun: 7:00 AM - 8:00 PM",
                serviceArea = "Nakawa, Bugolobi, Naguru, Ntinda",
                reviews = listOf(
                    Review("r3", "Alex M.", 4.5, "Replaced our office water tank in Nakawa smoothly.", "15 May 2025")
                ),
                services = listOf(
                    ServiceItem("srv_4", "Geyser Repair", "Water heater maintenance and installation", 80000),
                    ServiceItem("srv_5", "Water Tank Fitting", "Roof water tank connection", 120000)
                )
            )
        )
    )
    val providersFlow: Flow<List<ServiceProvider>> = _providersState.asStateFlow()
    val providers: List<ServiceProvider> get() = _providersState.value

    fun searchProviders(
        query: String,
        options: FilterOptions,
        page: Int = 1,
        pageSize: Int = 10
    ): List<ServiceProvider> {
        val filtered = providers.filter { p ->
            val matchesCategory = options.categoryId == "all" || p.categoryId == options.categoryId
            val matchesQuery = query.isBlank() ||
                    p.name.contains(query, ignoreCase = true) ||
                    p.categoryName.contains(query, ignoreCase = true) ||
                    p.aboutText.contains(query, ignoreCase = true)
            val matchesVerified = !options.verifiedOnly || p.isVerified
            val matchesAvailableToday = !options.availableTodayOnly || p.availability == ProviderAvailability.AVAILABLE_TODAY
            val matchesDistance = p.distanceKm <= options.maxDistanceKm
            val matchesPrice = p.startingPriceUGX <= options.maxPriceUGX

            matchesCategory && matchesQuery && matchesVerified && matchesAvailableToday && matchesDistance && matchesPrice
        }

        val sorted = when (options.sortOption) {
            SortOption.NEAREST -> filtered.sortedBy { it.distanceKm }
            SortOption.HIGHEST_RATED -> filtered.sortedByDescending { it.rating }
            SortOption.LOWEST_PRICE -> filtered.sortedBy { it.startingPriceUGX }
            SortOption.MOST_POPULAR -> filtered.sortedByDescending { it.reviewCount }
        }

        val startIndex = (page - 1) * pageSize
        return sorted.drop(startIndex).take(pageSize)
    }

    fun updateProviderProfile(
        providerId: String,
        name: String,
        businessName: String,
        phone: String,
        address: String,
        aboutText: String
    ) {
        val updated = _providersState.value.map { p ->
            if (p.id == providerId) {
                p.copy(
                    name = name,
                    businessName = businessName,
                    phone = phone,
                    address = address,
                    aboutText = aboutText
                )
            } else p
        }
        _providersState.value = updated
    }

    fun addProviderService(providerId: String, service: ServiceItem) {
        val updated = _providersState.value.map { p ->
            if (p.id == providerId) {
                val currentServices = p.services.toMutableList()
                currentServices.add(service)
                p.copy(services = currentServices)
            } else p
        }
        _providersState.value = updated
    }

    fun deleteProviderService(providerId: String, serviceId: String) {
        val updated = _providersState.value.map { p ->
            if (p.id == providerId) {
                p.copy(services = p.services.filter { it.id != serviceId })
            } else p
        }
        _providersState.value = updated
    }

    fun updateProviderAvailability(providerId: String, availability: ProviderAvailability, workingHours: String) {
        val updated = _providersState.value.map { p ->
            if (p.id == providerId) {
                p.copy(availability = availability, workingHours = workingHours)
            } else p
        }
        _providersState.value = updated
    }

    fun addPortfolioImage(providerId: String, title: String) {
        val updated = _providersState.value.map { p ->
            if (p.id == providerId) {
                val currentPortfolio = p.portfolioImages.toMutableList()
                currentPortfolio.add(title)
                p.copy(portfolioImages = currentPortfolio)
            } else p
        }
        _providersState.value = updated
    }

    fun addTechnician(providerId: String, technician: Technician) {
        val updated = _providersState.value.map { p ->
            if (p.id == providerId) {
                val currentTechs = p.technicians.toMutableList()
                currentTechs.add(technician)
                p.copy(technicians = currentTechs)
            } else p
        }
        _providersState.value = updated
    }

    private val _verificationSubmissions = MutableStateFlow<List<VerificationSubmission>>(emptyList())
    val verificationSubmissionsFlow: Flow<List<VerificationSubmission>> = _verificationSubmissions.asStateFlow()

    fun submitProviderVerification(
        providerId: String,
        nationalId: String,
        businessReg: String,
        documents: List<VerificationDocument>
    ) {
        val provider = providers.find { it.id == providerId } ?: providers.first()
        val submission = VerificationSubmission(
            submissionId = "sub_${System.currentTimeMillis()}",
            providerId = provider.id,
            providerName = provider.name,
            businessName = provider.businessName,
            categoryName = provider.categoryName,
            nationalIdNumber = nationalId,
            businessRegNumber = businessReg,
            documents = documents,
            submittedAt = "Today",
            status = VerificationStatus.PENDING_REVIEW
        )

        val updatedSubmissions = _verificationSubmissions.value.toMutableList()
        updatedSubmissions.add(0, submission)
        _verificationSubmissions.value = updatedSubmissions

        val updatedProviders = _providersState.value.map { p ->
            if (p.id == providerId) {
                p.copy(
                    verificationStatus = VerificationStatus.PENDING_REVIEW,
                    nationalIdNumber = nationalId,
                    businessRegNumber = businessReg,
                    verificationDocuments = documents
                )
            } else p
        }
        _providersState.value = updatedProviders
    }

    fun reviewVerification(submissionId: String, isApproved: Boolean, rejectionReason: String? = null) {
        val submission = _verificationSubmissions.value.find { it.submissionId == submissionId } ?: return
        val newStatus = if (isApproved) VerificationStatus.VERIFIED else VerificationStatus.REJECTED

        val updatedSubs = _verificationSubmissions.value.map { sub ->
            if (sub.submissionId == submissionId) {
                sub.copy(
                    status = newStatus,
                    rejectionReason = rejectionReason,
                    reviewedAt = "Just now"
                )
            } else sub
        }
        _verificationSubmissions.value = updatedSubs

        val updatedProviders = _providersState.value.map { p ->
            if (p.id == submission.providerId) {
                p.copy(
                    isVerified = isApproved,
                    verificationStatus = newStatus,
                    rejectionReason = rejectionReason
                )
            } else p
        }
        _providersState.value = updatedProviders
    }

    // Bookings & Quotations State
    private val _bookingsFlow = MutableStateFlow(
        listOf(
            Booking(
                id = "bk_101",
                providerId = "prov_1",
                providerName = "Bright Plumbing Solutions",
                categoryName = "Plumbing",
                serviceTitle = "Leak Repair",
                dateString = "Mon, 26 May 2025",
                timeString = "10:00 AM - 12:00 PM",
                status = BookingStatus.Pending,
                address = "Plot 14 Kisementi, Kampala",
                amountUGX = 50000,
                notes = "Kitchen sink pipe is leaking heavily under the counter."
            )
        )
    )
    val bookings: Flow<List<Booking>> = _bookingsFlow.asStateFlow()

    fun createBookingWithConflictCheck(newBooking: Booking): Result<Booking> {
        val hasConflict = _bookingsFlow.value.any { existing ->
            existing.providerId == newBooking.providerId &&
                    existing.dateString == newBooking.dateString &&
                    existing.timeString == newBooking.timeString &&
                    existing.status != BookingStatus.Cancelled
        }

        if (hasConflict) {
            return Result.failure(Exception("Scheduling conflict: This provider is already booked for ${newBooking.dateString} at ${newBooking.timeString}. Please choose another date or time slot."))
        }

        val currentList = _bookingsFlow.value.toMutableList()
        currentList.add(0, newBooking)
        _bookingsFlow.value = currentList
        return Result.success(newBooking)
    }

    fun updateBookingStatus(bookingId: String, newStatus: BookingStatus): Boolean {
        var updated = false
        val currentList = _bookingsFlow.value.map { bk ->
            if (bk.id == bookingId) {
                updated = true
                bk.copy(status = newStatus)
            } else bk
        }
        if (updated) {
            _bookingsFlow.value = currentList
        }
        return updated
    }

    fun cancelBooking(bookingId: String, reason: String) {
        val currentList = _bookingsFlow.value.map { bk ->
            if (bk.id == bookingId) {
                bk.copy(
                    status = BookingStatus.Cancelled,
                    cancellationReason = reason,
                    cancelledAt = "Just now"
                )
            } else bk
        }
        _bookingsFlow.value = currentList
    }

    // Quotations State
    private val _quotationsFlow = MutableStateFlow(
        listOf(
            Quotation(
                id = "quot_1",
                providerId = "prov_1",
                providerName = "Bright Plumbing Solutions",
                customerId = currentUser.id,
                customerName = currentUser.fullName,
                categoryName = "Plumbing",
                problemDescription = "Water leaking from upper roof tank pipe fittings.",
                preferredDate = "28 May 2025",
                preferredTimeSlot = "10:00 AM - 12:00 PM",
                address = "Kisementi, Kampala",
                proposedPriceUGX = 65000L,
                providerNotes = "Price includes 2 replacement pressure valves and labor.",
                validityDate = "Valid for 7 days",
                status = QuotationStatus.QUOTATION_SUBMITTED
            )
        )
    )
    val quotationsFlow: Flow<List<Quotation>> = _quotationsFlow.asStateFlow()

    fun requestQuotation(quotation: Quotation) {
        val currentList = _quotationsFlow.value.toMutableList()
        currentList.add(0, quotation)
        _quotationsFlow.value = currentList
    }

    fun submitProviderQuote(quotationId: String, priceUGX: Long, notes: String, validity: String) {
        val currentList = _quotationsFlow.value.map { q ->
            if (q.id == quotationId) {
                q.copy(
                    proposedPriceUGX = priceUGX,
                    providerNotes = notes,
                    validityDate = validity,
                    status = QuotationStatus.QUOTATION_SUBMITTED
                )
            } else q
        }
        _quotationsFlow.value = currentList
    }

    fun acceptQuotation(quotationId: String): Result<Booking> {
        val quotation = _quotationsFlow.value.find { it.id == quotationId }
            ?: return Result.failure(Exception("Quotation not found"))

        val updatedQuotes = _quotationsFlow.value.map { q ->
            if (q.id == quotationId) q.copy(status = QuotationStatus.ACCEPTED) else q
        }
        _quotationsFlow.value = updatedQuotes

        val booking = Booking(
            id = "bk_${System.currentTimeMillis()}",
            providerId = quotation.providerId,
            providerName = quotation.providerName,
            categoryName = quotation.categoryName,
            serviceTitle = "Custom Service (Quotation)",
            dateString = quotation.preferredDate,
            timeString = quotation.preferredTimeSlot,
            status = BookingStatus.Confirmed,
            address = quotation.address,
            amountUGX = quotation.proposedPriceUGX,
            notes = quotation.problemDescription,
            quotationId = quotationId
        )

        return createBookingWithConflictCheck(booking)
    }

    fun rejectQuotation(quotationId: String) {
        val currentList = _quotationsFlow.value.map { q ->
            if (q.id == quotationId) q.copy(status = QuotationStatus.REJECTED) else q
        }
        _quotationsFlow.value = currentList
    }

    val chatMessages = listOf(
        ChatMessage("m1", "Bright Plumbing Solutions", "Hi, I'd like to fix a leaking tap. Can you provide a quotation for the service?", "09:24 AM", true)
    )

    val notifications = listOf(
        NotificationItem("n1", "Booking Confirmed", "Your booking with Riverside Electricals has been confirmed.", "10 mins ago", "Booking", false)
    )

    val walletTransactions = listOf(
        WalletTransaction("tx_1", "Service Payment (Plumbing)", "26 May 2025 - 10:00 AM", 50000, false)
    )
}
