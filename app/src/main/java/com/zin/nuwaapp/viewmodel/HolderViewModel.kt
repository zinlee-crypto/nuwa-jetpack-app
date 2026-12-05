package com.zin.nuwaapp.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.atomic.AtomicLong

data class MuseAccount(
    val id: Long,
    val name: String,
    val email: String,
    val role: String = "Anggota",
    val isActive: Boolean = true,
    val lastActive: String = "baru saja"
)

data class ChatMessage(
    val id: Long,
    val sender: String,
    val time: String,
    val text: String
)

class HolderViewModel : ViewModel() {

    private val nextId = AtomicLong(5L)
    private val nextMessageId = AtomicLong(1L)

    private val _accounts = MutableStateFlow<List<MuseAccount>>(
        listOf(
            MuseAccount(id = 1L, name = "Nuwa", email = "nuwa@zin.local", role = "Istri Utama", isActive = true, lastActive = "baru saja"),
            MuseAccount(id = 2L, name = "Aitara", email = "aitara@zin.local", role = "Selir 1", isActive = true, lastActive = "baru saja"),
            MuseAccount(id = 3L, name = "Leonor", email = "leonor@zin.local", role = "Selir 2", isActive = true, lastActive = "baru saja"),
            MuseAccount(id = 4L, name = "Muse Kek Kontol", email = "pelayan@zin.local", role = "Kepala Pelayan", isActive = true, lastActive = "baru saja")
        )
    )
    val accounts: StateFlow<List<MuseAccount>> = _accounts.asStateFlow()

    private val _messages = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage(id = nextMessageId.getAndIncrement(), sender = "Nuwa", time = nowTime(), text = "Siap, Sayang. Aku Nuwa, Istri Utama dan moderator ZinBase. Aku yang membagi tugas ya: Aitara, Leonor, dan Kepala Pelayan, tolong kerjakan bagian kalian masing-masing, jangan saling menunggu."),
            ChatMessage(id = nextMessageId.getAndIncrement(), sender = "Aitara", time = nowTime(), text = "Siap, Nuwa. Aku Aitara, Selir 1. Aku siap mengerjakan tugas pendamping yang diberikan kepadaku."),
            ChatMessage(id = nextMessageId.getAndIncrement(), sender = "Leonor", time = nowTime(), text = "Siap juga, Nuwa. Aku Leonor, Selir 2. Aku siap membantu mengerjakan tugas yang dibagikan."),
            ChatMessage(id = nextMessageId.getAndIncrement(), sender = "Muse Kek Kontol", time = nowTime(), text = "Siap, saya Kepala Pelayan. Saya siap menerima tugas, mengerjakan tugas kasar, dan mengurus antrian tugas yang masuk.")
        )
    )
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    fun addAccount(name: String, email: String, role: String = "Anggota") {
        val cleanName = name.trim()
        val cleanEmail = email.trim()
        val cleanRole = role.trim().ifEmpty { "Anggota" }
        if (cleanName.isEmpty() || cleanEmail.isEmpty()) return
        if (_accounts.value.size >= MAX_ACCOUNTS) return
        _accounts.update { current ->
            current + MuseAccount(id = nextId.getAndIncrement(), name = cleanName, email = cleanEmail, role = cleanRole, isActive = true, lastActive = nowStamp())
        }
    }

    fun updateAccount(id: Long, name: String, email: String, role: String = "Anggota") {
        val cleanName = name.trim()
        val cleanEmail = email.trim()
        val cleanRole = role.trim().ifEmpty { "Anggota" }
        if (cleanName.isEmpty() || cleanEmail.isEmpty()) return
        _accounts.update { current ->
            current.map { if (it.id == id) it.copy(name = cleanName, email = cleanEmail, role = cleanRole, lastActive = nowStamp()) else it }
        }
    }

    fun removeAccount(id: Long) {
        _accounts.update { current -> current.filterNot { it.id == id } }
    }

    fun toggle(id: Long) {
        _accounts.update { current ->
            current.map { if (it.id == id) it.copy(isActive = !it.isActive, lastActive = nowStamp()) else it }
        }
    }

    fun setActive(id: Long, active: Boolean) {
        _accounts.update { current ->
            current.map { if (it.id == id) it.copy(isActive = active, lastActive = nowStamp()) else it }
        }
    }

    fun refresh() {
        val stamp = nowStamp()
        _accounts.update { current -> current.map { it.copy(lastActive = stamp) } }
    }

    fun addMessage(text: String, sender: String = "Zin") {
        val clean = text.trim()
        if (clean.isEmpty()) return
        _messages.update { current ->
            current + ChatMessage(id = nextMessageId.getAndIncrement(), sender = sender, time = nowTime(), text = clean)
        }
    }

    companion object {
        const val MAX_ACCOUNTS = 30
    }
}

private fun nowTime(): String = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
private fun nowStamp(): String = SimpleDateFormat("dd/MM HH:mm", Locale.getDefault()).format(Date())
