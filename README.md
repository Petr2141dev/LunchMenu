# Gusto Lunch Menu

Welcome! This repository contains my implementation of the Gusto technical assignment.
The project is based on the [Gusto Lunch Menu](READMETASK.md) specification provided in the assessment brief.

### This project has been tested only on this version

Android Studio Meerkat Feature Drop | 2024.3.2 Patch 1  
Build #AI-243.26053.27.2432.13536105, built on May 22, 2025  
Runtime version: 21.0.6+-13368085-b895.109 x86_64  
VM: OpenJDK 64-Bit Server VM by JetBrains s.r.o.  
Toolkit: sun.lwawt.macosx.LWCToolkit  
macOS 13.1  
GC: G1 Young Generation, G1 Concurrent GC, G1 Old Generation  
Memory: 2048M  
Cores: 8  
Metal Rendering is ON  
Registry:  
ide.experimental.ui=true  

### How to Run

```bash
git clone https://github.com/gustobot/Petr-Sulilo-And26.git
cd Petr-Sulilo-And26
# Then open in Android Studio
```

### Project Status & Roadmap
In addition to the code itself, there are a number of other factors that contribute to the overall quality of the product:

| Status | Task                                                                                                                                                                              |
| ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 🚀     | **[Git Flow Strategy.md](Git%20Flow%20Strategy.md)**: Implemented a branching strategy to manage feature development and releases.                                                                               |
| 🚀     | **Unit and Instrumented Tests**: Developed unit tests and instrumented tests to ensure code quality and functionality.                                                            |
| 🚀     | **Support for Configuration Changes**: Implemented support for handling device rotation and other configuration changes gracefully.                                               |
| 🚀     | **Documentation**: Comprehensive documentation has been created (like this page) to assist users and developers.                                                                  |
| TODO   | **Add ROOM Database**: Plan to implement a ROOM database for caching and a local data source to enhance data management and offline capabilities.                                 |
| TODO   | **Detailed Code Comments**: Plan to add thorough comments throughout the code for better understanding and maintainability.                                                       |
| TODO   | **Naming Conventions**: Plan to establish and follow consistent naming conventions throughout the codebase.                                                                       |
| TODO   | **Modularity**: Plan to refactor the project into multiple modules for better organization and scalability.                                                                       |
| TODO   | **Stability Monitoring and Event Analysis**: Plan to implement monitoring tools such as Crashlytics or Sentry to track app stability and user events.                             |
| TODO   | **CI/CD and Static Code Analysis**: Plan to set up Continuous Integration and Continuous Deployment (CI/CD) pipelines along with static code analysis for code quality assurance. |

This project was designed as an MVP (Minimum Viable Product) to demonstrate engineering capabilities and familiarity with modern Android development practices.

While implementing the core functionality, I identified several areas where the problem statement could benefit from further clarification to better align the solution with real user needs.

### Questions:

| Topic                  | Question / Clarification Request                                                                                    |
| ---------------------- | ------------------------------------------------------------------------------------------------------------------- |
| Design Mockups         | Are there any UI design mockups available to guide layout, color, and typography decisions?                         |
| Planning Functionality | What exactly is meant by “planning our week”? Does the app allow editing meals, reordering, or marking preferences? |
| Meal Interaction       | Should the user be able to change a meal name, swap meals across days, or remove meals?                             |
| Purpose of Meal Types  | How does the type of meal influence weekly planning? Or is this purely illustrative?                                |

### Problem Analysis

The provided lunch schedule is displayed correctly, but the current MVP implementation doesn't fully address the phrase "to help us plan our week."
A clarification of the real user pain point would help better align the app’s features with its goals.

For example, is the problem simply remembering the menu, or is it coordinating preferences, managing dietary constraints, or syncing across a team?

As this is a technical assessment, I’ve made reasonable assumptions based on the instructions and kept the implementation focused and clean.

### Tech Stack

| Category             | Technology / Library                        | Purpose                                        |
| -------------------- | ------------------------------------------- | ---------------------------------------------- |
| Language             | Kotlin                                      | Primary programming language                   |
| UI Framework         | Jetpack Compose (Material 3)                | Modern declarative UI framework                |
| Lifecycle & State    | ViewModel + viewmodel-compose + StateFlow   | Lifecycle-aware state management               |
| Asynchronous Work    | Kotlin Coroutines + kotlinx-coroutines-test | Background processing and coroutine testing    |
| Dependency Injection | Manual (Service Locator + ViewModelFactory) | Lightweight DI without Hilt or Koin            |
| Unit Testing         | JUnit + Coroutines Test                     | Testing use cases and business logic           |
| State Observation    | StateFlow + collectAsState()                | Reactive UI updates from ViewModel             |

## Architecture
MVVM + clean architecture  
data -> domain <- presentation

This assignment was treated as a technical showcase. While questions about the real-world application of "planning" remain, the implemented solution demonstrates:

- Code structure and layering
    
- Use of modern Android tools (Compose, Coroutines, StateFlow)
    
- Thoughtful handling of asynchronous operations and loading states
    
- A scalable and testable approach that could be extended further during a follow-up session
    

If needed, I’d be happy to iterate on the solution with clarified requirements in a future round.

### Contact  
If you have any questions or would like to get in touch, feel free to contact me:

Email: petr2141@gmail.com  
LinkedIn: linkedin.com/in/peter-sulilo  
I'm open to feedback, suggestions, or collaboration opportunities.  


