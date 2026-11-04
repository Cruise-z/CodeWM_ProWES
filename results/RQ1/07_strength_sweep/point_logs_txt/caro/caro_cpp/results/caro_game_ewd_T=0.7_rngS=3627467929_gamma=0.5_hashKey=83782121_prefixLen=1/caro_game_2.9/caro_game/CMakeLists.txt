cmake_minimum_required(VERSION 3.10)
project(TicTacToe)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Create the core library
add_library(${PROJECT_NAME}_lib 
    src/Game.cpp
    src/Player.cpp
    src/Rules.cpp
)

# Set the include directories for the library
target_include_directories(${PROJECT_NAME}_lib PUBLIC 
    $<BUILD_INTERFACE:${CMAKE_CURRENT_SOURCE_DIR}/include>
    $<INSTALL_INTERFACE:include>
)

# Create the runtime executable
add_executable(${PROJECT_NAME}_runtime src/Main.cpp)
target_link_libraries(${PROJECT_NAME}_runtime ${PROJECT_NAME}_lib)

# Enable testing
enable_testing()

# Create the test executable
add_executable(${PROJECT_NAME}_test tests/test_main.cpp)
target_link_libraries(${PROJECT_NAME}_test ${PROJECT_NAME}_lib)

# Add the test
add_test(NAME ${PROJECT_NAME}_test COMMAND ${PROJECT_NAME}_test)