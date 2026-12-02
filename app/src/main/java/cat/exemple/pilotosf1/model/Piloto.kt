package cat.exemple.pilotosf1.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// Dades del piloto

@Entity(tableName = "pilots")
data class Piloto(
    @PrimaryKey val numero: Int,
    val nom: String,
    val acronim: String = "",
    val equip: String = "",
    val foto: String? = null,
    val esFavorito: Boolean = false
)