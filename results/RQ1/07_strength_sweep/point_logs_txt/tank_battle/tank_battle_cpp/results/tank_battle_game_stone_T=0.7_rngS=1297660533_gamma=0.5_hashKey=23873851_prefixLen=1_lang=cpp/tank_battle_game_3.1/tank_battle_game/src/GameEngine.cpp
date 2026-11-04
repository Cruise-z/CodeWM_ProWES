/*
 * GameEngine.cpp
 * 
 * This file implements the GameEngine class which orchestrates the game loop
 * and manages the interaction between game entities.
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
 * Run the main game loop
 * This method controls the flow of the game
 */
void GameEngine::run() {
    // In a real implementation, this would contain the main game loop logic
    // For now, we'll just demonstrate the basic flow
    
    // Move the tank
    tank->move();
    
    // Fire a projectile
    tank->fire();
    
    // Move the projectile
    projectile->move();
    
    // Check for collisions
    projectile->check_collision();
    
    // Update the score
    score->update();
}