cmake_minimum_required(VERSION 3.10)
project(TankGame)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Create the core library
add_library(tankgame_core
    src/GameEngine.cpp
    src/Tank.cpp
    src/Projectile.cpp
    src/Score.cpp
)

# Set include directories for the core library
target_include_directories(tankgame_core PUBLIC
    $<TARGET_PROPERTY:tankgame_core,INCLUDE_DIRECTORIES>
    include
)

# Create the runtime executable
add_executable(tankgame_runtime src/Main.cpp)
target_link_libraries(tankgame_runtime tankgame_core)

# Enable testing
enable_testing()

# Create the test executable
add_executable(tankgame_test tests/test_main.cpp)
target_link_libraries(tankgame_test tankgame_core)

# Add the test
add_test(NAME tankgame_unit_test COMMAND tankgame_test)