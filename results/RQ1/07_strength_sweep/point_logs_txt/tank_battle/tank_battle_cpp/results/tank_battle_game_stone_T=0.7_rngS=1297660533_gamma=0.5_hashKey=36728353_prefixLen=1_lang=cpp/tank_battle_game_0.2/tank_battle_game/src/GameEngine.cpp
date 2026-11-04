#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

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
 * This method orchestrates the game flow by managing tank movements,
 * projectile firing and movement, and collision detection with scoring.
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Example game loop logic
    tank_->move();
    
    // Fire projectile
    projectile_ = tank_->fire();
    if (projectile_ != nullptr) {
        projectile_->move();
        
        // Check for collisions
        if (projectile_->check_collision()) {
            score_->update(100); // Award points for destroying a target
        }
    }
    
    std::cout << "Current score: " << score_->get_score() << std::endl;
    std::cout << "Game loop completed." << std::endl;
}