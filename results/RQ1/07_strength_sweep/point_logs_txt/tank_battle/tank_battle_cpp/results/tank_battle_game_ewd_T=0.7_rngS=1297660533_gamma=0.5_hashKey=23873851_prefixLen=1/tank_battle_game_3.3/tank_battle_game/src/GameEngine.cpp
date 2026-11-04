/*
 * GameEngine.cpp
 * 
 * This file implements the GameEngine class which orchestrates the main game logic.
 * It manages the tank, projectile, and score components during the game lifecycle.
 */

#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * Constructor for GameEngine
 * Initializes the game components
 */
GameEngine::GameEngine() {
    // Initialize the tank, projectile, and score components
    tank = new Tank();
    projectile = new Projectile();
    score = new Score();
}

/**
 * Destructor for GameEngine
 * Cleans up dynamically allocated resources
 */
GameEngine::~GameEngine() {
    delete tank;
    delete projectile;
    delete score;
}

/**
 * Run method
 * Executes the main game loop
 */
void GameEngine::run() {
    // Example game loop - in a real implementation this would contain
    // more complex game logic including input handling, physics updates,
    // rendering, etc.
    
    // For now, we'll simulate basic interactions
    tank->move();
    tank->fire();
    projectile->move();
    
    // Check for collisions and update score
    if (projectile->check_collision()) {
        score->update(100); // Add 100 points for a successful hit
    }
}