import SwiftUI

/// A heading with a chevron that shows or hides its content when tapped.
struct Collapsible<Content: View>: View {
    let title: String
    let content: Content
    @State private var isOpen: Bool

    init(title: String, isOpen: Bool = false, @ViewBuilder content: () -> Content) {
        self.title = title
        self.content = content()
        _isOpen = State(initialValue: isOpen)
    }

    var body: some View {
        ThemeReader { theme in
            VStack(alignment: .leading, spacing: 0) {
                Button {
                    isOpen.toggle()
                } label: {
                    HStack(spacing: Spacing.two) {
                        ThemedView(type: .backgroundElement, cornerRadius: 12) {
                            Image(systemName: "chevron.right")
                                .font(.system(size: 14, weight: .bold))
                                .foregroundStyle(theme.text)
                                .rotationEffect(.degrees(isOpen ? -90 : 90))
                                .frame(width: Spacing.four, height: Spacing.four)
                        }
                        ThemedText(title, type: .small)
                            .multilineTextAlignment(.leading)
                    }
                }
                .buttonStyle(PressedOpacityButtonStyle())

                if isOpen {
                    ThemedView(type: .backgroundElement, cornerRadius: Spacing.three) {
                        content
                            .frame(maxWidth: .infinity, alignment: .leading)
                            .padding(Spacing.four)
                    }
                    .padding(.top, Spacing.three)
                    .padding(.leading, Spacing.four)
                    .transition(.opacity)
                }
            }
            .background(theme.background)
            .animation(.easeOut(duration: 0.2), value: isOpen)
        }
    }
}

private struct PressedOpacityButtonStyle: ButtonStyle {
    func makeBody(configuration: Configuration) -> some View {
        configuration.label.opacity(configuration.isPressed ? 0.7 : 1)
    }
}
