package com.nexishub.app.ui

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.nexishub.app.R

/** Test des icônes de service en 3D (série A, 29/11/2026), dans
 * res/drawable-nodpi. Elles remplacent le carré blanc et le pictogramme plat
 * quand le carré est assez grand pour qu'elles restent lisibles ; en dessous,
 * le pictogramme plat actuel est gardé. Générées avec ChatGPT. */
object Icones3D {
    /** Interrupteur du test : mettre `false` pour revenir au tout plat. */
    var enabled = true

    /** Taille minimale du carré pour afficher la 3D. */
    val minimumSize: Dp = 44.dp

    /** Icône principale plate du service → image 3D de ce service. */
    private val byMainIcon: Map<Int, Int> = mapOf(
        R.drawable.ph_wrench to R.drawable.i3d_plomberie,
        R.drawable.ph_lightning to R.drawable.i3d_electricite,
        R.drawable.ph_snowflake to R.drawable.i3d_climatisation,
        R.drawable.ph_laptop to R.drawable.i3d_informatique,
        R.drawable.ph_pen_nib to R.drawable.i3d_graphisme,
        R.drawable.ph_scissors to R.drawable.i3d_coiffure,
        R.drawable.ph_broom to R.drawable.i3d_nettoyage,
        R.drawable.ph_plant to R.drawable.i3d_jardinage,
        R.drawable.ph_squares_four to R.drawable.i3d_autre,
        R.drawable.ph_paint_roller to R.drawable.i3d_peinture,
        R.drawable.ph_truck to R.drawable.i3d_demenagement,
    )

    /** Image 3D du service, ou `null` pour garder le pictogramme plat. */
    fun drawable(mainIcon: Int, size: Dp): Int? =
        if (enabled && size >= minimumSize) byMainIcon[mainIcon] else null

    val all: Collection<Int> get() = byMainIcon.values
}
