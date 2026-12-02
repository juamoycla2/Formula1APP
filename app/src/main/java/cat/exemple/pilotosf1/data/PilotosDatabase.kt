package cat.exemple.pilotosf1.data

import androidx.room.Database
import androidx.room.RoomDatabase
import cat.exemple.pilotosf1.model.Piloto

@Database(entities = [Piloto::class], version = 1)
abstract class PilotosDatabase : RoomDatabase() {
    abstract fun pilotoDao(): PilotoDao
}