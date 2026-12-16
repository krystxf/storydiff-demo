#if DEBUG
import Storydiff
import SwiftUI

final class ThemedViewStories: StoryCollection {
    override class var title: String { "Components/ThemedView" }

    override class var stories: [Story] {
        [
            Story("Background") { box(.background, label: "background") },
            Story("Background element") { box(.backgroundElement, label: "backgroundElement") },
            Story("Background selected") { box(.backgroundSelected, label: "backgroundSelected") },
        ]
    }

    private static func box(_ type: ThemeColor, label: String) -> some View {
        ThemedView(type: type, cornerRadius: Spacing.three) {
            ThemedText(label)
                .frame(maxWidth: .infinity, alignment: .leading)
                .padding(Spacing.four)
        }
    }
}
#endif
