#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Runs the main game loop
 */
void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
        
        // Check for collision
        if (projectile_->check_collision()) {
            // Update score when collision occurs
            score_->update();
        }
    }
    
    std::cout << "Game ended." << std::endl;
}