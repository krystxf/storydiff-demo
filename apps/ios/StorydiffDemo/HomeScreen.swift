import SwiftUI
#if DEBUG
import Storydiff
#endif

struct HomeScreen: View {
    @State private var showsStories = false

    var body: some View {
        ThemeReader { theme in
            VStack(spacing: Spacing.three) {
                VStack(spacing: Spacing.four) {
                    Image(systemName: "square.stack.3d.up.fill")
                        .font(.system(size: 64))
                        .foregroundStyle(Color(hex: 0x3C87F7))
                    ThemedText("Welcome to Storydiff", type: .title)
                        .multilineTextAlignment(.center)
                }
                .padding(.horizontal, Spacing.four)
                .frame(maxHeight: .infinity)

                ThemedText("GET STARTED", type: .code)

                ThemedView(type: .backgroundElement, cornerRadius: Spacing.four) {
                    VStack(spacing: Spacing.three) {
                        HintRow(title: "Try editing") { ThemedText("HomeScreen.swift", type: .code) }
                        HintRow(title: "Add stories") { ThemedText("*Stories.swift", type: .code) }
                        HintRow(title: "Capture") { ThemedText("xcodebuild test", type: .code) }
                    }
                    .padding(.horizontal, Spacing.three)
                    .padding(.vertical, Spacing.four)
                }

                #if DEBUG
                Button {
                    showsStories = true
                } label: {
                    ThemedText("Open stories", type: .linkPrimary)
                }
                #endif
            }
            .padding(.horizontal, Spacing.four)
            .padding(.bottom, Spacing.three)
            .frame(maxWidth: 800, maxHeight: .infinity)
            .frame(maxWidth: .infinity)
            .background(theme.background)
        }
        #if DEBUG
        .sheet(isPresented: $showsStories) {
            StoryBrowser()
        }
        #endif
    }
}
