import Storydiff
import XCTest

/// Renders every story to PNGs. Run by the storydiff-ios action; in Xcode, it prints the
/// folder it wrote to.
final class StorydiffTests: XCTestCase {
    @MainActor func testStories() throws {
        try StoryCapture.run()
    }
}
