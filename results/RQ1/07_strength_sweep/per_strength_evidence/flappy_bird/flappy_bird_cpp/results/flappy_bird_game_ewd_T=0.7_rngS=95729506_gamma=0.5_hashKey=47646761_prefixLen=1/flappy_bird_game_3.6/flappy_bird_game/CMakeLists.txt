cmake_minimum_required(VERSION 3.10)
project(FlappyBird)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Create the core library
add_library(flappybird_lib 
    src/Bird.cpp
    src/Pipe.cpp
    src/Score.cpp
    src/Game.cpp
)

# Set the include directories for the library
target_include_directories(flappybird_lib PUBLIC 
    $<BUILD_INTERFACE:${CMAKE_CURRENT_SOURCE_DIR}/include>
    $<INSTALL_INTERFACE:include>
)

# Create the runtime executable
add_executable(flappybird_runtime src/Main.cpp)
target_link_libraries(flappybird_runtime flappybird_lib)

# Enable testing
enable_testing()

# Create the test executable
add_executable(flappybird_test tests/test_main.cpp)
target_link_libraries(flappybird_test flappybird_lib)

# Add the test
add_test(NAME flappybird_test COMMAND flappybird_test)