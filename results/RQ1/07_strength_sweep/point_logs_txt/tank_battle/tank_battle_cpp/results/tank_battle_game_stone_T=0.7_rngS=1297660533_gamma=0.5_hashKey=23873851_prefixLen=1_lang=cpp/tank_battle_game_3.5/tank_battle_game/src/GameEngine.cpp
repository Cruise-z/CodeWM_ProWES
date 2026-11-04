/*
 * GameEngine.cpp
 * 
 * This file implements the GameEngine class which orchestrates the game loop
 * and manages the interaction between game entities like Tank, Projectile, and Score.
 */

#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * Constructor for GameEngine
 * Initializes game components
 */
GameEngine::GameEngine() : tank(nullptr), projectile(nullptr), score(nullptr) {
    // Initialize the game components
    tank = new Tank();
    projectile = new Projectile();
    score = new Score();
}

/**
 * Destructor for GameEngine
 * Cleans up allocated resources
 */
GameEngine::~GameEngine() {
    // Clean up allocated resources
    delete tank;
    delete projectile;
    delete score;
}

/**
 * Runs the main game loop
 * Orchestrates the flow of the game
 */
void GameEngine::run() {
    // Game loop - this is a simplified version for demonstration
    // In a full implementation, this would contain the actual game logic
    // and would continue running until game over conditions are met
    
    // Move the tank
    tank->move();
    
    // Fire a projectile from the tank
    tank->fire();
    
    // Move the projectile
    projectile->move();
    
    // Check for collisions
    projectile->check_collision();
    
    // Update the score (this would typically be called when a tank is destroyed)
    score->update();
}