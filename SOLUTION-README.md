## How long you spent on the assignment:
First 3 hours to implement the basic timeline, UI with swimlanes and proportional event sizing.
Additional 1 hour to adjust code and apply Clean Architecture principles.

## What you like about your implementation: 
1. **Clean Architecture**: Clear separation between models, UI, and utilities
2. **Modern Tech Stack**: Jetpack Compose, Material Design 3
3. **Scalability**: Efficient lane allocation algorithm for overlapping events
4. **Readability**: Well-commented code with meaningful variable names

## What you would change if you were going to do it again: 
1. **Enhanced UI/UX**: Spend more time on design details and user interactions.
2. **Additional Features**: Implement editing, zooming, and drag-and-drop functionality.
3. **Performance Optimization**: Use `LazyColumn` and `LazyRow` to improve performance and still manage multi-scroll.
4. **Testing**: Write comprehensive unit and UI tests from the start.

## How you made your design decisions. For example, if you looked at other timelines for inspiration, please note that:
1. **Research**: Reviewed popular timeline applications such as ClickUp and OfficeTimeline to find UI patterns for inspiration.
2. **User-Centric Design**: Focused on clarity and ease of understanding for users.
3. **Simplicity**: Chose a straightforward layout to effectively communicate event durations and overlaps.
4. **Scalability**: Designed the lane allocation algorithm to handle varying numbers of events efficiently.

## How you would test this if you had more time: 
1. **Unit Tests**: Write tests for the lane allocation algorithm to ensure correct placement of events.
2. **UI Tests**: Implement Compose UI tests to verify the visual correctness of the timeline
3. **Performance Tests**: Benchmark the app with large datasets to ensure smooth scrolling and rendering.

## Any special instructions on how to build/run your app:
Same as the original base project

