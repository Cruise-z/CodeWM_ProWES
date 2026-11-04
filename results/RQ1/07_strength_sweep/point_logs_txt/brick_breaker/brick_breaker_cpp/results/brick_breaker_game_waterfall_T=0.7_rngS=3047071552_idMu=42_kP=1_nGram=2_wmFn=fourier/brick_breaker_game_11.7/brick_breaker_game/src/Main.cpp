/*
 * Main.cpp
 * 
 * Entry point for the Pong game application.
 * This file serves as the thin runtime bootstrap,
 * delegating to the Game class for execution.
 */

#include "Game.h"

/**
 * Main function serving as the entry point for the Pong game.
 * 
 * @return int Exit status of the program
 */
int main() {
    // Create a Game instance and run it
    Game game;
    game.run();
    
    return 0;
}