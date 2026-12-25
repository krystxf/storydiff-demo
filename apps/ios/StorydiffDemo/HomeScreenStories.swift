#if DEBUG
import Storydiff
import SwiftUI

final class HomeScreenStories: StoryCollection {
    override class var title: String { "Screens/Home" }

    override class var stories: [Story] {
        [
            Story("Default", layout: .fullscreen) { HomeScreen() },
        ]
    }
}
#endif
