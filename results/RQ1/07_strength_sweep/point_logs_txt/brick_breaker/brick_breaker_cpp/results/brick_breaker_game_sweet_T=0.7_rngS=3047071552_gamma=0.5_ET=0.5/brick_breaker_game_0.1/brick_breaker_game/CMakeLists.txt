cmake_minimum_required(VERSION 3.10)
project(PongGame)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Create the core library
add_library(pong_core 
    src/Game.cpp
    src/Ball.cpp
    src/Paddle.cpp
    src/Brick.cpp
    src/Collision.cpp
    src/Score.cpp
)

# Include directories for the core library
target_include_directories(pong_core PUBLIC include)

# Create the runtime executable
add_executable(pong_runtime src/Main.cpp)
target_link_libraries(pong_runtime pong_core)

# Enable testing
enable_testing()

# Create the test executable
add_executable(pong_test tests/test_main.cpp)
target_link_libraries(pong_test pong_core)

# Add the test to ctest
add_test(NAME pong_test COMMAND pong_test)