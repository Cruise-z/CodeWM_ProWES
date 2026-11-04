/*
 * GameEngine.cpp
 *
 * This source file implements the GameEngine class, which orchestrates the
 * main game loop and coordinates the interactions between game entities.
 */

#include "GameEngine.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(std::make_unique<Tank>(0, 0)),
      projectile_(nullptr),
      score_(std::make_unique<Score>()),
      is_running_(true) {}

/**
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() = default;

/**
 * @brief Run the main game loop
 *
 * This method executes the primary game loop, which handles
 * updating game state, processing input, rendering, and managing
 * interactions between game entities.
 */
void GameEngine::run() {
    // Example game loop logic
    while (is_running_) {
        // Process input
        // Update game state
        tank_->move(10, 10);
        
        // Fire projectile (example)
        projectile_ = std::unique_ptr<Projectile>(tank_->fire(50, 50));
        
        if (projectile_) {
            projectile_->move();
            
            // Check for collision with target (simplified)
            Tank target(5, 5);
            if (projectile_->check_collision(target)) {
                score_->update(100);
            }
        }
        
        // Break after one iteration for this simple example
        is_running_ = false;
    }
}