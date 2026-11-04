cmake_minimum_required(VERSION 3.10)
project(SnakeGame)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Create the core library
add_library(snake_core 
    src/Game.cpp
    src/Snake.cpp
    src/Food.cpp
    src/Map.cpp
    src/Rules.cpp
)

# Include directories for the core library
target_include_directories(snake_core PUBLIC 
    $<TARGET_PROPERTY:snake_core,INTERFACE_INCLUDE_DIRECTORIES>
    include
)

# Create the runtime executable
add_executable(snake_runtime src/Main.cpp)
target_link_libraries(snake_runtime snake_core)

# Enable testing
enable_testing()

# Create the test executable
add_executable(snake_test tests/test_main.cpp)
target_link_libraries(snake_test snake_core)

# Add the test
add_test(NAME snake_game_test COMMAND snake_test)