/*
 * Main.cpp
 * 
 * This file serves as the runtime entry point for the TankGame application.
 * It initializes the game engine and runs the main game loop.
 */

#include <iostream>
#include "GameEngine.h"

/**
 * @brief Entry point of the application
 * @return Exit status of the program
 */
int main() {
    try {
        // Initialize the game engine
        GameEngine game_engine;
        
        // Run the game
        game_engine.run();
        
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Error: " << e.what() << std::endl;
        return 1;
    }
}