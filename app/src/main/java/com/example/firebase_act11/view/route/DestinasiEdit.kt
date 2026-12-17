import com.example.firebase_act11.view.route.DestinasiNavigasi
import com.example.firebase_act11.R

object DestinasiEdit: DestinasiNavigasi {
    override val route = "item_edit"
    override val titleRes = R.string.edit_siswa
    const val itemIdArgs = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArgs"
}