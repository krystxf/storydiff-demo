import SwiftUI
import UIKit

/// The demo's colours, text styles and spacing; the same values as the Expo demo's
/// `src/constants/theme.ts`, so both demos look and diff alike.
enum ThemeColor {
    case text
    case background
    case backgroundElement
    case backgroundSelected
    case textSecondary
}

struct ThemeColors {
    let text: Color
    let background: Color
    let backgroundElement: Color
    let backgroundSelected: Color
    let textSecondary: Color

    subscript(color: ThemeColor) -> Color {
        switch color {
        case .text: text
        case .background: background
        case .backgroundElement: backgroundElement
        case .backgroundSelected: backgroundSelected
        case .textSecondary: textSecondary
        }
    }
}

enum Colors {
    static let light = ThemeColors(
        text: Color(hex: 0x000000),
        background: Color(hex: 0xFFFFFF),
        backgroundElement: Color(hex: 0xF0F0F3),
        backgroundSelected: Color(hex: 0xE0E1E6),
        textSecondary: Color(hex: 0x60646C)
    )

    static let dark = ThemeColors(
        text: Color(hex: 0xFFFFFF),
        background: Color(hex: 0x000000),
        backgroundElement: Color(hex: 0x212225),
        backgroundSelected: Color(hex: 0x2E3135),
        textSecondary: Color(hex: 0xB0B4BA)
    )

    static func theme(_ scheme: ColorScheme) -> ThemeColors {
        scheme == .dark ? dark : light
    }
}

enum Spacing {
    static let half: CGFloat = 2
    static let one: CGFloat = 4
    static let two: CGFloat = 8
    static let three: CGFloat = 16
    static let four: CGFloat = 24
    static let five: CGFloat = 32
    static let six: CGFloat = 64
}

extension Color {
    /// An sRGB colour from `0xRRGGBB`.
    init(hex: UInt32) {
        self.init(
            .sRGB,
            red: Double((hex >> 16) & 0xFF) / 255,
            green: Double((hex >> 8) & 0xFF) / 255,
            blue: Double(hex & 0xFF) / 255
        )
    }
}

/// The current theme's colours, like the Expo demo's `useTheme()`.
struct ThemeReader<Content: View>: View {
    @Environment(\.colorScheme) private var colorScheme
    @ViewBuilder let content: (ThemeColors) -> Content

    var body: some View {
        content(Colors.theme(colorScheme))
    }
}
