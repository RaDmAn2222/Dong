package com.radman2222.dong.viewmodel

import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.lifecycle.ViewModel
import com.radman2222.dong.domain.Currency
import com.radman2222.dong.domain.Expense
import com.radman2222.dong.domain.Group
import com.radman2222.dong.domain.Person
import com.radman2222.dong.repository.DongRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.math.BigDecimal
import java.time.LocalDate
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import androidx.lifecycle.viewModelScope
import com.radman2222.dong.repository.SettingsRepository
import com.radman2222.dong.ui.state.AddExpenseUiState
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DongViewModel(
    private val repository: DongRepository,
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    enum class ThemeMode {
        SYSTEM,
        LIGHT,
        DARK
    }

    val groups = repository.getGroups()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    private val _selectedGroup = MutableStateFlow<Group?>(null)
    val selectedGroup = _selectedGroup.asStateFlow()

    private val _selectedExpense = MutableStateFlow<Expense?>(null)
    val selectedExpense = _selectedExpense.asStateFlow()

    private val _selectedPerson = MutableStateFlow<Person?>(null)
    val selectedPerson = _selectedPerson.asStateFlow()

    private val _people =
        MutableStateFlow<Set<Person>>(emptySet())

    val people = _people.asStateFlow()

    val themeMode = settingsRepository.themeMode
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            ThemeMode.SYSTEM
        )

    val notifications = settingsRepository.notifications
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            false
        )

    val preferredCurrency = settingsRepository.preferredCurrency
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            Currency.USD
        )

    fun addGroup(
        name: String,
        currency: Currency
    ) {
        viewModelScope.launch {
            repository.addGroup(name, currency)
        }
    }

    fun addGroup(
        name: String,
        currency: Currency,
        imagePath: String?,
        onSuccess: (Int) -> Unit
    ) {
        viewModelScope.launch {
            val group = repository.addGroup(name, currency, imagePath)
            onSuccess(group.id)
        }
    }

    fun removeGroup(group: Group) {
        viewModelScope.launch {
            repository.removeGroup(group)
        }
    }

    fun removeGroup(groupId: Int) {
        viewModelScope.launch {
            repository.removeGroup(groupId)
        }
    }

    fun clearGroups() {
        viewModelScope.launch {
            repository.clear()
        }
    }

    fun loadGroup(groupId: Int) {
        viewModelScope.launch {
            _selectedGroup.value = repository.getGroup(groupId)
        }
    }

    fun loadExpense(
        groupId: Int,
        expenseId: Int
    ) {
        viewModelScope.launch {
            _selectedExpense.value =
                repository.getExpense(groupId, expenseId)
        }
    }

    fun loadPerson(
        groupId: Int,
        personId: Int
    ) {
        viewModelScope.launch {
            _selectedPerson.value =
                repository.getPerson(groupId, personId)
        }
    }

    fun loadPeople(groupId: Int) {
        viewModelScope.launch {
            _people.value =
                repository.getPeople(groupId)
        }
    }

    fun addPerson(name: String, groupID: Int) {
        viewModelScope.launch {
            repository.addPerson(name, groupID)
        }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch {
            settingsRepository.setThemeMode(mode)
        }
    }

    fun setNotifications(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepository.setNotifications(enabled)
        }
    }

    fun setPreferredCurrency(currency: Currency) {
        viewModelScope.launch {
            settingsRepository.setPreferredCurrency(currency)
        }
    }

    private val _totalExpensesUSD = MutableStateFlow(BigDecimal.ZERO)
    val totalExpensesUSD: StateFlow<BigDecimal> = _totalExpensesUSD.asStateFlow()

    fun loadTotalExpensesUSD() {
        viewModelScope.launch {
            _totalExpensesUSD.value = repository.totalExpensesUSD()
        }
    }

    private val _totalExpensesIRT = MutableStateFlow(BigDecimal.ZERO)
    val totalExpensesIRT = _totalExpensesIRT.asStateFlow()

    fun loadTotalExpensesIRT() {
        viewModelScope.launch {
            _totalExpensesIRT.value = repository.totalExpensesIRT()
        }
    }

    private val _biggestExpenseUSD = MutableStateFlow(BigDecimal.ZERO)
    val biggestExpenseUSD = _biggestExpenseUSD.asStateFlow()

    fun loadBiggestExpenseUSD() {
        viewModelScope.launch {
            _biggestExpenseUSD.value = repository.biggestExpenseUSD()
        }
    }

    private val _biggestExpenseIRT = MutableStateFlow(BigDecimal.ZERO)
    val biggestExpenseIRT = _biggestExpenseIRT.asStateFlow()

    fun loadBiggestExpenseIRT() {
        viewModelScope.launch {
            _biggestExpenseIRT.value = repository.biggestExpenseIRT()
        }
    }

    private val _mostActiveGroup = MutableStateFlow("")
    val mostActiveGroup = _mostActiveGroup.asStateFlow()

    fun loadMostActiveGroup() {
        viewModelScope.launch {
            _mostActiveGroup.value = repository.mostActiveGroup()
        }
    }

    private val _averageExpenseUSD = MutableStateFlow(BigDecimal.ZERO)
    val averageExpenseUSD = _averageExpenseUSD.asStateFlow()

    fun loadAverageExpenseUSD() {
        viewModelScope.launch {
            _averageExpenseUSD.value = repository.averageExpensesUSD()
        }
    }

    private val _averageExpenseIRT = MutableStateFlow(BigDecimal.ZERO)
    val averageExpenseIRT = _averageExpenseIRT.asStateFlow()

    fun loadAverageExpenseIRT() {
        viewModelScope.launch {
            _averageExpenseIRT.value = repository.averageExpensesIRT()
        }
    }

    private val _whoPaidMostUSD = MutableStateFlow("")
    val whoPaidMostUSD = _whoPaidMostUSD.asStateFlow()

    fun loadWhoPaidMostUSD() {
        viewModelScope.launch {
            _whoPaidMostUSD.value = repository.whoPaidMostUSD()
        }
    }

    private val _whoPaidMostIRT = MutableStateFlow("")
    val whoPaidMostIRT = _whoPaidMostIRT.asStateFlow()

    fun loadWhoPaidMostIRT() {
        viewModelScope.launch {
            _whoPaidMostIRT.value = repository.whoPaidMostIRT()
        }
    }

    fun addExpense(
        groupID: Int,
        title: String,
        purchaser: Person?,
        participants: SnapshotStateMap<Person, Boolean>,
        amount: String,
        date: LocalDate?,
        note: String,
        onComplete: () -> Unit
    ) {
        viewModelScope.launch {
            repository.addExpense(
                groupID,
                title,
                purchaser,
                participants.filterValues { it }.keys,
                BigDecimal(amount),
                date,
                note
            )
            onComplete()
        }
    }

    fun deleteExpense(groupID: Int, expenseID: Int) {
        viewModelScope.launch {
            repository.deleteExpense(groupID, expenseID)
        }
    }

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    val filteredGroups = combine(
        groups,
        searchQuery
    ) { groups, query ->

        if (query.isBlank()) {
            groups
        } else {
            groups.filter {
                it.getName().contains(query, ignoreCase = true)
            }
        }

    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    fun updateGroup(
        groupID: Int,
        name: String,
        currency: Currency,
        imagePath: String?
    ) {
        viewModelScope.launch {
            repository.updateGroup(groupID, name, currency, imagePath)
        }
    }

    fun updateExpense(
        groupID: Int,
        expenseID: Int,
        title: String,
        purchaser: Person?,
        participants: SnapshotStateMap<Person, Boolean>,
        amount: String,
        date: LocalDate?,
        note: String
    ) {
        val participants = participants
            .filterValues { it }
            .keys
        viewModelScope.launch {
            repository.updateExpense(
                groupID,
                expenseID,
                title,
                purchaser,
                participants,
                BigDecimal(amount),
                date,
                note
            )
        }
    }

    fun deletePerson(groupID: Int, personID: Int) {
        viewModelScope.launch {
            repository.deletePerson(groupID, personID)
        }
    }

    fun updatePerson(groupID: Int, personID: Int, name: String?) {
        viewModelScope.launch {
            repository.updatePerson(groupID, personID, name)

        }
    }

    fun loadInsights() {
        viewModelScope.launch {
            _totalExpensesUSD.value = repository.totalExpensesUSD()
            _totalExpensesIRT.value = repository.totalExpensesIRT()
            _biggestExpenseUSD.value = repository.biggestExpenseUSD()
            _biggestExpenseIRT.value = repository.biggestExpenseIRT()
            _averageExpenseUSD.value = repository.averageExpensesUSD()
            _averageExpenseIRT.value = repository.averageExpensesIRT()
            _whoPaidMostUSD.value = repository.whoPaidMostUSD()
            _whoPaidMostIRT.value = repository.whoPaidMostIRT()
            _mostActiveGroup.value = repository.mostActiveGroup()
        }
    }

    private val _addExpenseUiState =
        MutableStateFlow(AddExpenseUiState())

    val addExpenseUiState = _addExpenseUiState.asStateFlow()

    fun updateExpenseTitleUiState(title: String) {

        _addExpenseUiState.value =
            _addExpenseUiState.value.copy(
                title = title
            )

    }

    fun updateExpenseAmountUiState(amount: String) {

        _addExpenseUiState.value =
            _addExpenseUiState.value.copy(
                amount = amount
            )

    }

    fun updateExpensePurchaserUiState(person: Person?) {

        _addExpenseUiState.value =
            _addExpenseUiState.value.copy(
                purchaser = person
            )

    }

    fun updateExpenseParticipantUiState(
        person: Person,
        selected: Boolean
    ) {

        val participants =
            _addExpenseUiState.value.participants.toMutableMap()

        participants[person] = selected

        _addExpenseUiState.value =
            _addExpenseUiState.value.copy(
                participants = participants
            )

    }

    fun initializeExpenseParticipants(
        people: Set<Person>
    ) {

        val currentParticipants =
            _addExpenseUiState.value.participants.toMutableMap()

        var changed = false

        // Add any newly created people
        people.forEach { person ->

            if (!currentParticipants.containsKey(person)) {

                currentParticipants[person] = false

                changed = true

            }

        }

        // Remove people that no longer exist (optional but recommended)
        val iterator = currentParticipants.keys.iterator()

        while (iterator.hasNext()) {

            val person = iterator.next()

            if (person !in people) {

                iterator.remove()

                changed = true

            }

        }

        // Set a default purchaser if necessary
        var purchaser = _addExpenseUiState.value.purchaser

        if (purchaser == null && people.isNotEmpty()) {

            purchaser = people.first()

            changed = true

        }

        if (changed) {

            _addExpenseUiState.value =
                _addExpenseUiState.value.copy(
                    participants = currentParticipants,
                    purchaser = purchaser
                )

        }

    }

    fun updateExpenseDateUiState(date: LocalDate?) {

        _addExpenseUiState.value =
            _addExpenseUiState.value.copy(
                date = date
            )

    }

    fun updateExpenseNoteUiState(note: String) {

        _addExpenseUiState.value =
            _addExpenseUiState.value.copy(
                note = note
            )

    }

    fun clearAddExpenseUiState() {

        _addExpenseUiState.value =
            AddExpenseUiState()

    }
}