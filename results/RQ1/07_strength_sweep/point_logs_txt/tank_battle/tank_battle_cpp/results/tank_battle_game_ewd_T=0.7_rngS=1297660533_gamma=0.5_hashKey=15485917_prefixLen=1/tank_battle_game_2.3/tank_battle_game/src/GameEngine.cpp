/*
 * GameEngine.cpp
 *
 * This file implements the GameEngine class, which orchestrates the
 * main game loop and manages the interaction between game entities.
 */

#include "GameEngine.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(std::make_unique<Tank>(0, 0)),
      projectile_(std::make_unique<Projectile>(0, 0, 0, 0)),
      score_(std::make_unique<Score>()) {}

/**
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() = default;

/**
 * @brief Run the main game loop
 *
 * This method executes the primary game loop, which handles
 * updating game state, processing input, and rendering the game.
 */
void GameEngine::run() {
    // In a real implementation, this would contain the main game loop
    // with input processing, state updates, and rendering logic
    
    // For this simplified version, we'll just demonstrate the basic
    // orchestration of the components
    
    // Move the tank
    tank_->move(10, 10);
    
    // Fire a projectile from the tank
    tank_->fire(20, 20);
    
    // Move the projectile
    projectile_->move();
    
    // Check for collisions
    if (projectile_->check_collision(*tank_)) {
        // Update score when collision occurs
        score_->update(100);
    }
    
    // Print current state for demonstration
    std::cout << "Game running..." << std::endl;
    std::cout << "Tank position: (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
    std::cout << "Projectile position: (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
    std::cout << "Current score: " << score_->get_score() << std::endl;
}