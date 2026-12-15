import SwiftUI
import UIKit

/// Text in one of the demo's text styles, coloured from the theme.
struct ThemedText: View {
    enum Kind {
        case `default`, title, small, smallBold, subtitle, link, linkPrimary, code
    }

    let text: String
    var type: Kind = .default
    var themeColor: ThemeColor?

    init(_ text: String, type: Kind = .default, themeColor: ThemeColor? = nil) {
        self.text = text
        self.type = type
        self.themeColor = themeColor
    }

    var body: some View {
        ThemeReader { theme in
            let style = TextStyle(type)
            Text(text)
                .font(style.font)
                // React Native's lineHeight: each line is `lineHeight` tall, the text centred in it.
                .lineSpacing(style.extraLineSpacing)
                .padding(.vertical, style.extraLineSpacing / 2)
                .foregroundStyle(type == .linkPrimary ? Color(hex: 0x3C87F7) : theme[themeColor ?? .text])
        }
    }
}

private struct TextStyle {
    let font: Font
    let extraLineSpacing: CGFloat

    init(_ kind: ThemedText.Kind) {
        switch kind {
        case .small: self.init(size: 14, lineHeight: 20, weight: .medium)
        case .smallBold: self.init(size: 14, lineHeight: 20, weight: .bold)
        case .default: self.init(size: 16, lineHeight: 24, weight: .medium)
        case .title: self.init(size: 48, lineHeight: 52, weight: .semibold)
        case .subtitle: self.init(size: 32, lineHeight: 44, weight: .semibold)
        case .link, .linkPrimary: self.init(size: 14, lineHeight: 30, weight: .regular)
        case .code: self.init(size: 12, lineHeight: nil, weight: .medium, monospaced: true)
        }
    }

    private init(size: CGFloat, lineHeight: CGFloat?, weight: UIFont.Weight, monospaced: Bool = false) {
        let uiFont = monospaced
            ? UIFont.monospacedSystemFont(ofSize: size, weight: weight)
            : UIFont.systemFont(ofSize: size, weight: weight)
        font = Font(uiFont as CTFont)
        extraLineSpacing = lineHeight.map { max(0, $0 - uiFont.lineHeight) } ?? 0
    }
}
