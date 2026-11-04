/*
 * Main.cpp
 * 
 * This file serves as the runtime entry point for the TankGame.
 * It initializes the game engine and runs the main game loop.
 */

#include "GameEngine.h"

/**
 * Main function - entry point of the application
 * 
 * @return int exit status of the program
 */
int main() {
    // Create an instance of the GameEngine
    GameEngine game_engine;
    
    // Run the game loop
    game_engine.run();
    
    return 0;
}