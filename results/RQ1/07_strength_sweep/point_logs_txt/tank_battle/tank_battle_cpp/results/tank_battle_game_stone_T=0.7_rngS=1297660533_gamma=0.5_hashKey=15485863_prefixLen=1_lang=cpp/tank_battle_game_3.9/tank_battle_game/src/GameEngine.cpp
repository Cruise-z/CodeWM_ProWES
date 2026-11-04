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
                           score_(new Score()) {}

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
    std::cout << "Starting game..." << std::endl;
    
    // Move the tank
    tank_->move(10, 0);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
    
    // Fire a projectile
    projectile_ = tank_->fire();
    std::cout << "Projectile fired from tank position" << std::endl;
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
        
        // Check for collision
        if (projectile_->check_collision(*tank_)) {
            std::cout << "Projectile hit tank!" << std::endl;
            score_->update(100);
            std::cout << "Score updated to: " << score_->get_score() << std::endl;
        }
    }
    
    std::cout << "Game ended." << std::endl;
}