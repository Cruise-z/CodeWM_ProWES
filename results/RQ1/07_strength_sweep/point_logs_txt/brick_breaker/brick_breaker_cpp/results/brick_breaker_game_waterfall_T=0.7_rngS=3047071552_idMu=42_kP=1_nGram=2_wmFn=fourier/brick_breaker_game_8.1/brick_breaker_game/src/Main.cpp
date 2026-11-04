/*
 * Main.cpp
 * 
 * Entry point for the Pong game application.
 * This file serves as the thin runtime bootstrap,
 * delegating to the Game class for execution.
 */

#include <iostream>
#include "Game.h"

/**
 * Main function serving as the entry point for the Pong game.
 * 
 * @return int Exit status of the program
 */
int main() {
    try {
        // Create and run the game
        Game game;
        game.run();
    } catch (const std::exception& e) {
        std::cerr << "Error: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}