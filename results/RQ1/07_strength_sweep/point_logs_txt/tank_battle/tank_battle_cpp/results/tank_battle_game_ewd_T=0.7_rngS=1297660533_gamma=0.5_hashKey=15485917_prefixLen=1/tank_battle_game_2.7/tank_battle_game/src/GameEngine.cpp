/*
 * GameEngine.cpp
 *
 * This file implements the GameEngine class which orchestrates the game loop
 * and manages the interaction between game entities like Tank, Projectile, and Score.
 */

#include "GameEngine.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() 
    : tank_(std::make_unique<Tank>(0, 0)),
      projectile_(nullptr),
      score_(std::make_unique<Score>()) {
}

/**
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() = default;

/**
 * @brief Run the main game loop
 *
 * This method starts the game execution and manages the game lifecycle.
 * It handles the coordination between different game components.
 */
void GameEngine::run() {
    // Example game loop - in a real implementation this would be more complex
    // and handle input, rendering, etc.
    
    // Move the tank
    tank_->move(10, 10);
    
    // Fire a projectile
    projectile_ = tank_->fire(20, 20);
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
        
        // Check for collision (simplified)
        Tank target(15, 15);
        if (projectile_->check_collision(target)) {
            // Update score when collision occurs
            score_->update(100);
        }
    }
    
    // Print current score for demonstration
    std::cout << "Current score: " << score_->get_score() << std::endl;
}