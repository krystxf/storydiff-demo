import SwiftUI

/// A container filled with one of the theme's background colours.
struct ThemedView<Content: View>: View {
    var type: ThemeColor
    var cornerRadius: CGFloat
    let content: Content

    init(type: ThemeColor = .background, cornerRadius: CGFloat = 0, @ViewBuilder content: () -> Content) {
        self.type = type
        self.cornerRadius = cornerRadius
        self.content = content()
    }

    var body: some View {
        ThemeReader { theme in
            content.background(theme[type], in: RoundedRectangle(cornerRadius: cornerRadius))
        }
    }
}
