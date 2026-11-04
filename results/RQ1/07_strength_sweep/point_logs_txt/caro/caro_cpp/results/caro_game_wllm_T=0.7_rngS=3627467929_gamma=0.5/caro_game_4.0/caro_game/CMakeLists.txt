cmake_minimum_required(VERSION 3.10)
project(tic_tac_toe)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Create the core library
add_library(tic_tac_toe_lib 
    src/Game.cpp
    src/Player.cpp
    src/Rules.cpp
)

# Set include directories for the library
target_include_directories(tic_tac_toe_lib PUBLIC include)

# Create the runtime executable
add_executable(tic_tac_toe_runtime src/Main.cpp)
target_link_libraries(tic_tac_toe_runtime tic_tac_toe_lib)

# Enable testing
enable_testing()

# Create the test executable
add_executable(tic_tac_toe_test tests/test_main.cpp)
target_link_libraries(tic_tac_toe_test tic_tac_toe_lib)

# Add the test
add_test(NAME tic_tac_toe_test COMMAND tic_tac_toe_test)