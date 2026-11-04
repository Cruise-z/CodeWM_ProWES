/*
 * GameEngine.cpp
 *
 * This file implements the GameEngine class which orchestrates the
 * overall game logic, including tank movement, projectile handling,
 * and scoring.
 */

#include "GameEngine.h"

/**
 * Constructor for GameEngine
 */
GameEngine::GameEngine() {}

/**
 * Destructor for GameEngine
 */
GameEngine::~GameEngine() {}

/**
 * Run the main game loop
 *
 * This method controls the flow of the game, including updating
 * game state, handling user input, and rendering (if applicable).
 */
void GameEngine::run() {
    // In a more complete implementation, this would contain the main game loop
    // that updates game state, handles input, and renders the game
    
    // For now, we'll just demonstrate the basic orchestration by moving the tank
    // and firing a projectile
    tank_.move();
    tank_.fire();
    
    // Move the projectile
    projectile_.move();
    
    // Check for collisions
    if (projectile_.check_collision()) {
        score_.update();
    }
}