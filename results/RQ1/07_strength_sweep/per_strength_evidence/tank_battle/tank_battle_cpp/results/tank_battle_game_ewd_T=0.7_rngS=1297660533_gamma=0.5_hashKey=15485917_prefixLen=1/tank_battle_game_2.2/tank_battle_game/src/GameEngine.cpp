/*
 * GameEngine.cpp
 * 
 * This file implements the GameEngine class which orchestrates the main game loop
 * and manages the interaction between game entities.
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
 * This method initializes the game state and runs the main loop until the game ends
 */
void GameEngine::run() {
    // Initialize game state
    std::cout << "Starting Tank Game..." << std::endl;
    
    // Example game loop - in a real implementation this would be more complex
    // and handle input, rendering, etc.
    for (int i = 0; i < 3; ++i) {
        // Move the tank
        tank_->move(i * 10, i * 10);
        
        // Fire projectile (if not already fired)
        if (!projectile_) {
            projectile_ = std::unique_ptr<Projectile>(tank_->fire(100, 100));
        }
        
        // Move projectile
        if (projectile_) {
            projectile_->move();
        }
        
        // Update score
        score_->update(10);
        
        // Display current state
        std::cout << "Tank at (" << tank_->get_x() << ", " << tank_->get_y() 
                  << "), Score: " << score_->get_score() << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score_->get_score() << std::endl;
}