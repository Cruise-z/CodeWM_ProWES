cmake_minimum_required(VERSION 3.10)
project(SnakeGame)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Create the core library
add_library(snake_lib 
    src/Game.cpp
    src/Snake.cpp
    src/Food.cpp
    src/Map.cpp
    src/Rules.cpp
)

# Set include directories for the library
target_include_directories(snake_lib PUBLIC 
    $<TARGET_PROPERTY:snake_lib,INCLUDE_DIRECTORIES>
    include
)

# Create the runtime executable
add_executable(snake_game src/Main.cpp)
target_link_libraries(snake_game snake_lib)

# Enable testing
enable_testing()

# Create the test executable
add_executable(snake_test tests/test_main.cpp)
target_link_libraries(snake_test snake_lib)

# Add the test
add_test(NAME snake_test COMMAND snake_test)