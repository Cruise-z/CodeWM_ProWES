cmake_minimum_required(VERSION 3.10)
project(TankGame)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Create the core library
add_library(tank_game_lib 
    src/GameEngine.cpp
    src/Tank.cpp
    src/Projectile.cpp
    src/Score.cpp
)

# Include directories for the library
target_include_directories(tank_game_lib PUBLIC include)

# Create the runtime executable
add_executable(tank_game_runtime src/Main.cpp)
target_link_libraries(tank_game_runtime tank_game_lib)

# Enable testing
enable_testing()

# Create the test executable
add_executable(tank_game_test tests/test_main.cpp)
target_link_libraries(tank_game_test tank_game_lib)

# Add the test
add_test(NAME tank_game_test COMMAND tank_game_test)