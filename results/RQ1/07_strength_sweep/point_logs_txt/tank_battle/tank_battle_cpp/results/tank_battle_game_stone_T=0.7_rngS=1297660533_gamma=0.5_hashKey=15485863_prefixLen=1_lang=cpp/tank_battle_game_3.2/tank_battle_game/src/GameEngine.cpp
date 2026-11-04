#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine object
 * 
 * Initializes all game components including tank, projectile, and score
 */
GameEngine::GameEngine() : tank_(new Tank(100, 100)), 
                           projectile_(nullptr), 
                           score_(new Score()) {
}

/**
 * @brief Runs the main game loop
 * 
 * Executes the primary game logic including:
 * - Tank movement
 * - Tank firing
 * - Projectile movement
 * - Collision detection
 * - Score updates
 */
void GameEngine::run() {
    // Move the tank
    tank_->move(10, 0);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
        
        // Check for collision with the tank
        if (projectile_->check_collision(*tank_)) {
            // Update score when collision occurs
            score_->update(100);
            
            // Clean up the projectile
            delete projectile_;
            projectile_ = nullptr;
        }
    }
    
    // Print current score
    std::cout << "Current score: " << score_->get_score() << std::endl;
}