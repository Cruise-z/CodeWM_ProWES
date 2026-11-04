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
    
    if (projectile_) {
        // Move the projectile
        projectile_->move(2, 2);
        
        // Check for collisions
        Tank target_tank(3, 3);
        if (projectile_->check_collision(target_tank)) {
            // Update score when collision occurs
            score_->update(100);
        }
    }
    
    std::cout << "Game over. Final score: " << score_->get_score() << "\n";
}