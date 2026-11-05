/*
 * GameEngine.cpp
 * 
 * This file implements the GameEngine class, which orchestrates the main game loop
 * and coordinates between tank, projectile, and score components.
 */

#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {
}

/**
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method executes the primary game loop, handling
 * tank movement, firing, projectile updates, and collision detection.
 */
void GameEngine::run() {
    // Move the tank
    tank_->move();
    
    // Fire a projectile (if conditions allow)
    projectile_ = tank_->fire();
    
    // If a projectile was fired, move it
    if (projectile_ != nullptr) {
        projectile_->move();
        
        // Check for collision
        if (projectile_->check_collision()) {
            // Update score when collision occurs
            score_->update();
        }
    }
}