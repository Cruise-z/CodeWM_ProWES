/*
 * GameEngine.cpp
 *
 * This file implements the GameEngine class which orchestrates the
 * overall game logic, including tank movement, projectile handling, and scoring.
 */

#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * Constructor for GameEngine
 *
 * Initializes the game engine with default null pointers for game entities.
 */
GameEngine::GameEngine()
    : tank_(nullptr),
      projectile_(nullptr),
      score_(nullptr) {
    // Initialize the game entities
    tank_ = new Tank();
    projectile_ = new Projectile();
    score_ = new Score();
}

/**
 * Destructor for GameEngine
 *
 * Cleans up dynamically allocated resources.
 */
GameEngine::~GameEngine() {
    // Clean up the game entities
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * Run the main game loop
 *
 * This method contains the primary game loop that controls the flow
 * of the game, calling necessary methods on game entities.
 */
void GameEngine::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the basic flow
    
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    tank_->fire();
    
    // Move the projectile
    projectile_->move();
    
    // Check for collisions
    projectile_->check_collision();
    
    // Update the score (in a real implementation, this would be based on actual events)
    score_->update();
}