cmake_minimum_required(VERSION 3.10)
project(FlappyBird)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Create the core library
add_library(flappybird_core 
    src/Bird.cpp
    src/Pipe.cpp
    src/Score.cpp
    src/Game.cpp
)

# Set the include directories for the core library
target_include_directories(flappybird_core PUBLIC include)

# Create the runtime executable
add_executable(flappybird_runtime src/Main.cpp)
target_link_libraries(flappybird_runtime flappybird_core)

# Enable testing
enable_testing()

# Create the test executable
add_executable(flappybird_test tests/test_main.cpp)
target_link_libraries(flappybird_test flappybird_core)

# Add the test
add_test(NAME flappybird_test COMMAND flappybird_test)