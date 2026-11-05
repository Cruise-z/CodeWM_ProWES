/*
 * GameEngine.cpp
 * 
 * This file implements the GameEngine class which orchestrates the game loop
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
 * This method initializes the game state and runs the main game loop
 * until the game ends.
 */
void GameEngine::run() {
    // Initialize game state
    std::cout << "Starting Tank Game..." << std::endl;
    
    // Example game loop logic
    // In a real implementation, this would contain the actual game loop
    // with input handling, updating, rendering, etc.
    
    // Move the tank
    tank_->move(10, 10);
    
    // Fire a projectile
    projectile_ = tank_->fire(20, 20);
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
    }
    
    // Check for collision and update score
    if (projectile_) {
        Tank target(20, 20);
        if (projectile_->check_collision(target)) {
            score_->update(100);
        }
    }
    
    // Display final score
    std::cout << "Final Score: " << score_->get_score() << std::endl;
    
    std::cout << "Game ended." << std::endl;
}