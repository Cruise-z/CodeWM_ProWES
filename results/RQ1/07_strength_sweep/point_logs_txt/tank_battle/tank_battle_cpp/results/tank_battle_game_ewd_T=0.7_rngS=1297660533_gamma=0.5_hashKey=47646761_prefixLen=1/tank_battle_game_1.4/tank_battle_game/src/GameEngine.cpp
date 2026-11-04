#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance
 */
GameEngine::GameEngine()
    : tank_(new Tank(0, 0)),
      projectile_(nullptr),
      score_(new Score()) {
}

/**
 * @brief Runs the main game loop
 */
void GameEngine::run() {
    std::cout << "Starting tank game...\n";
    
    // Move the tank
    tank_->move(1, 1);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_) {
        projectile_->move(2, 2);
    }
    
    // Check for collisions
    if (projectile_ && tank_) {
        // Create a target tank at the projectile's position to simulate a hit
        Tank target_tank(3, 3);
        
        // Check if projectile hits the target tank
        if (projectile_->check_collision(target_tank)) {
            // Update score when tank is destroyed
            score_->update(100);
        }
    }
    
    std::cout << "Game over. Final score: " << score_->get_score() << "\n";
}