package app.vela.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp

/** A motorbike glyph for the Motorbike mode pill. Material Icons "two_wheeler" (Apache License 2.0),
 *  on its own 24 unit grid: [Sym] is generated from Material Symbols and has no two-wheeler. */
object MotorbikeIcon {
    val TwoWheeler: ImageVector by lazy {
        ImageVector.Builder(
            name = "MotorbikeIcon.TwoWheeler", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).addPath(pathData = addPathNodes(PATH), fill = SolidColor(Color.Black)).build()
    }

    private const val PATH =
        "M19.44,9.03L15.41,5H11v2h3.59l2,2H5c-2.8,0 -5,2.2 -5,5s2.2,5 5,5c2.46,0 4.45,-1.69 4.9,-4h1.65l2.77,-2.77" +
            "c-0.21,0.54 -0.32,1.14 -0.32,1.77 0,2.8 2.2,5 5,5s5,-2.2 5,-5c0,-2.65 -1.97,-4.77 -4.56,-4.97z" +
            "M7.82,15C7.4,16.15 6.28,17 5,17c-1.63,0 -3,-1.37 -3,-3s1.37,-3 3,-3c1.28,0 2.4,0.85 2.82,2H5v2h2.82z" +
            "M19,17c-1.65,0 -3,-1.35 -3,-3s1.35,-3 3,-3 3,1.35 3,3 -1.35,3 -3,3z"
}
