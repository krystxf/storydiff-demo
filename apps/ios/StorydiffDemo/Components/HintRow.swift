import SwiftUI

/// A label with a hint in a highlighted snippet on the right.
struct HintRow<Hint: View>: View {
    var title: String
    let hint: Hint

    init(title: String = "Try editing", @ViewBuilder hint: () -> Hint) {
        self.title = title
        self.hint = hint()
    }

    var body: some View {
        HStack(alignment: .top, spacing: 0) {
            ThemedText(title, type: .small)
            Spacer(minLength: Spacing.two)
            ThemedView(type: .backgroundSelected, cornerRadius: Spacing.two) {
                hint
                    .padding(.vertical, Spacing.half)
                    .padding(.horizontal, Spacing.three)
            }
        }
    }
}

extension HintRow where Hint == ThemedText {
    init(title: String = "Try editing", hint: String = "app/index.tsx") {
        self.init(title: title) { ThemedText(hint, themeColor: .textSecondary) }
    }
}
