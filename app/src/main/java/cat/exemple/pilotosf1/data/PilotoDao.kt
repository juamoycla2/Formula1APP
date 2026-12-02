package cat.exemple.pilotosf1.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import cat.exemple.pilotosf1.model.Piloto

@Dao
interface PilotoDao {
    @Query("SELECT * FROM pilots ORDER BY numero")
    suspend fun llegirTots(): List<Piloto>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarTots(pilotos: List<Piloto>)

    @Query("UPDATE pilots SET esFavorito = :favorit WHERE numero = :numero")
    suspend fun definirFavorit(numero: Int, favorit: Boolean)
}