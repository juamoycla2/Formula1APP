package cat.exemple.pilotosf1.ui

import android.app.Application
import android.content.Context
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import cat.exemple.pilotosf1.data.F1ApiService
import cat.exemple.pilotosf1.data.PilotosDatabase
import cat.exemple.pilotosf1.model.Piloto
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

// Guarda l'estat i la llògica
private val Context.configuracioDataStore by preferencesDataStore(name = "configuracio")
private val CLAU_TEMA = stringPreferencesKey("tema")

class PilotosViewModel(application: Application) : AndroidViewModel(application) {

    private val database = Room.databaseBuilder(
        application,
        PilotosDatabase::class.java,
        "pilotos.db"
    ).build()

    private val pilotoDao = database.pilotoDao()

    var pilotos by mutableStateOf(emptyList<Piloto>())
        private set

    var carregant by mutableStateOf(true)
        private set

    var missatgeError by mutableStateOf<String?>(null)
        private set

    var numeroDetall by mutableStateOf<Int?>(null)
        private set

    var nomesFavorits by mutableStateOf(false)
        private set

    var tema by mutableStateOf("SISTEMA")
        private set

    var configuracioOberta by mutableStateOf(false)
        private set

    var calendariObert by mutableStateOf(false)
        private set

    private var iniciat = false
    private val api = F1ApiService()

    fun iniciar() {
        if (iniciat) return
        iniciat = true
        carregarPilotsGuardats()
        carregarTema()
    }

    fun carregarPilotsGuardats() {
        viewModelScope.launch {
            carregant = true
            missatgeError = null
            try {
                pilotos = pilotoDao.llegirTots()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                missatgeError = "No s'han pogut llegir els pilotos desats"
            } finally {
                carregant = false
            }
        }
    }

    fun actualitzarPilots() {
        viewModelScope.launch {
            carregant = pilotos.isEmpty()
            missatgeError = null
            try {
                val favoritsGuardats = pilotoDao.llegirTots()
                    .filter { it.esFavorito }
                    .map { it.numero }

                val resposta = api.getPilotos()
                check(resposta.isNotEmpty())

                val pilotosActualitzats = resposta.map { piloto ->
                    piloto.copy(esFavorito = piloto.numero in favoritsGuardats)
                }

                pilotoDao.guardarTots(pilotosActualitzats)
                pilotos = pilotoDao.llegirTots()

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                if (pilotos.isEmpty()) missatgeError = "No s'han pogut carregar els pilotos."
            } finally {
                carregant = false
            }
        }
    }

    private fun carregarTema() {
        viewModelScope.launch {
            val preferencies = getApplication<Application>().configuracioDataStore.data.first()
            tema = preferencies[CLAU_TEMA] ?: "SISTEMA"
        }
    }

    fun obrirDetall(numero: Int) {
        numeroDetall = numero
    }

    fun tancarDetall() {
        numeroDetall = null
    }

    fun canviarFiltre() {
        nomesFavorits = !nomesFavorits
    }

    fun canviarFavorit(numero: Int) {
        val piloto = pilotos.firstOrNull { it.numero == numero } ?: return
        val nouFavorit = !piloto.esFavorito

        pilotos = pilotos.map {
            if (it.numero == numero) it.copy(esFavorito = nouFavorit) else it
        }

        viewModelScope.launch { pilotoDao.definirFavorit(numero, nouFavorit) }
    }

    fun canviarTema(nouTema: String) {
        tema = nouTema
        viewModelScope.launch {
            getApplication<Application>().configuracioDataStore.edit { preferencies ->
                preferencies[CLAU_TEMA] = nouTema
            }
        }
    }

    fun obrirConfiguracio() {
        configuracioOberta = true
    }

    fun tancarConfiguracio() {
        configuracioOberta = false
    }

    fun obrirCalendari() {
        calendariObert = true
    }

    fun tancarCalendari() {
        calendariObert = false
    }
}