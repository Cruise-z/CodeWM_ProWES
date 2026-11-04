cmake_minimum_required(VERSION 3.10)
project(PongGame)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Create the core library
add_library(pong_lib 
    src/Game.cpp
    src/Ball.cpp
    src/Paddle.cpp
    src/Brick.cpp
    src/Collision.cpp
    src/Score.cpp
)

# Include directories for the library
target_include_directories(pong_lib PUBLIC include)

# Create the runtime executable
add_executable(pong_game src/Main.cpp)
target_link_libraries(pong_game pong_lib)

# Enable testing
enable_testing()

# Create the test executable
add_executable(pong_test tests/test_main.cpp)
target_link_libraries(pong_test pong_lib)

# Add the test
add_test(NAME pong_test COMMAND pong_test)