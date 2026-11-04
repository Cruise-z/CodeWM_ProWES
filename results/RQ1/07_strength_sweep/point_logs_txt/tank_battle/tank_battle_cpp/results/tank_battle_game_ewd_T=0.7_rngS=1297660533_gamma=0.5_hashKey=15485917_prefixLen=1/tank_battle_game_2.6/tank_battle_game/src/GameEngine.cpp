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
    // In a more complete implementation, this would contain the actual game loop
    // with input processing, state updates, and rendering logic
    
    // For this simplified version, we'll just demonstrate the basic orchestration
    std::cout << "Starting game engine..." << std::endl;
    
    // Example of coordinating entities
    tank_->move(10, 10);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
    
    // Fire projectile from tank
    if (tank_->fire(20, 20)) {
        std::cout << "Projectile fired!" << std::endl;
    }
    
    // Move projectile
    projectile_->move();
    std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
    
    // Check for collision
    if (projectile_->check_collision(*tank_)) {
        std::cout << "Projectile hit tank!" << std::endl;
        score_->update(100);
        std::cout << "Score updated to: " << score_->get_score() << std::endl;
    }
    
    std::cout << "Game engine finished." << std::endl;
}