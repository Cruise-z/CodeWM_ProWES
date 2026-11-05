cmake_minimum_required(VERSION 3.10)
project(TicTacToe)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Create the core library
add_library(tictactoe_lib 
    src/Game.cpp
    src/Player.cpp
    src/Rules.cpp
)

# Set include directories for the library
target_include_directories(tictactoe_lib PUBLIC 
    $<BUILD_INTERFACE:${CMAKE_CURRENT_SOURCE_DIR}/include>
    $<INSTALL_INTERFACE:include>
)

# Create the runtime executable
add_executable(tictactoe_runtime src/Main.cpp)
target_link_libraries(tictactoe_runtime tictactoe_lib)

# Enable testing
enable_testing()

# Create the test executable
add_executable(tictactoe_test tests/test_main.cpp)
target_link_libraries(tictactoe_test tictactoe_lib)

# Add the test
add_test(NAME tictactoe_test COMMAND tictactoe_test)