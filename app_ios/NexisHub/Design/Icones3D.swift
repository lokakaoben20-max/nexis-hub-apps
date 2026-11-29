import Foundation
import CoreGraphics

/// Test des icônes de service en 3D (série A, 29/11/2026), dans
/// Resources/Icones3D.xcassets. Elles remplacent le carré blanc et le
/// pictogramme plat quand le carré est assez grand pour qu'elles restent
/// lisibles ; en dessous, le pictogramme plat actuel est gardé.
/// Générées avec ChatGPT : voir design/icones-3d du dépôt de conception.
enum Icones3D {
    /// Interrupteur du test : mettre `false` pour revenir au tout plat.
    static var enabled = true

    /// Taille minimale du carré pour afficher la 3D (points).
    static let minimumSize: CGFloat = 44

    /// Icône principale plate du service → image 3D de ce service.
    private static let byMainIcon: [String: String] = [
        "ph_wrench": "i3d_plomberie",
        "ph_lightning": "i3d_electricite",
        "ph_snowflake": "i3d_climatisation",
        "ph_laptop": "i3d_informatique",
        "ph_pen_nib": "i3d_graphisme",
        "ph_scissors": "i3d_coiffure",
        "ph_broom": "i3d_nettoyage",
        "ph_plant": "i3d_jardinage",
        "ph_squares_four": "i3d_autre",
        "ph_paint_roller": "i3d_peinture",
        "ph_truck": "i3d_demenagement",
    ]

    /// Nom de l'image 3D, ou `nil` pour garder le pictogramme plat.
    static func name(forMainIcon icon: String, size: CGFloat) -> String? {
        guard enabled, size >= minimumSize else { return nil }
        return byMainIcon[icon]
    }

    /// Toutes les images 3D attendues (pour le test du paquet).
    static var allNames: [String] { Array(byMainIcon.values).sorted() }
}
