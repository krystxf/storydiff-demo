#if DEBUG
import Storydiff
import SwiftUI

final class HintRowStories: StoryCollection {
    override class var title: String { "Components/HintRow" }

    override class var stories: [Story] {
        [
            Story("Default") { HintRow() },
            Story("Custom content") { HintRow(title: "Open Storybook", hint: "npm run storybook") },
        ]
    }
}
#endif
