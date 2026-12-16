#if DEBUG
import Storydiff
import SwiftUI

final class CollapsibleStories: StoryCollection {
    override class var title: String { "Components/UI/Collapsible" }

    override class var stories: [Story] {
        [
            Story("Default") { collapsible(title: "Tap to expand") },
            Story("Long title") {
                collapsible(title: "A much longer heading that shows how the title wraps next to the chevron")
            },
        ]
    }

    private static func collapsible(title: String) -> some View {
        Collapsible(title: title) {
            ThemedText("This content is hidden until the heading is pressed.", type: .small)
        }
    }
}
#endif
