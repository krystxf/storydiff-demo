#if DEBUG
import Storydiff
import SwiftUI

final class ThemedTextStories: StoryCollection {
    override class var title: String { "Components/ThemedText" }

    private static let sentence = "The quick brown fox jumps over the lazy dog"

    override class var stories: [Story] {
        [
            Story("Default") { ThemedText(sentence) },
            Story("Title") { ThemedText("Title", type: .title) },
            Story("Subtitle") { ThemedText("Subtitle", type: .subtitle) },
            Story("Small") { ThemedText(sentence, type: .small) },
            Story("Small bold") { ThemedText(sentence, type: .smallBold) },
            Story("Link") { ThemedText("Link", type: .link) },
            Story("Link primary") { ThemedText("Primary link", type: .linkPrimary) },
            Story("Code") { ThemedText("npx expo start", type: .code) },
            Story("Secondary") { ThemedText(sentence, themeColor: .textSecondary) },
            Story("Paragraph") {
                ThemedText(
                    "Visual regression tests catch unintended UI changes by comparing screenshots of every story before and after a change, in light and dark mode."
                )
            },
        ]
    }
}
#endif
