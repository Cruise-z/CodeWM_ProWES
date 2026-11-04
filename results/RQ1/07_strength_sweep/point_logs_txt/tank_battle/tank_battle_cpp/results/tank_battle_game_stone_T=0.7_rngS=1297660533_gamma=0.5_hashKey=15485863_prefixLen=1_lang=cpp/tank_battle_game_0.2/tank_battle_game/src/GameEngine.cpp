#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(new Score()) {
}

/**
 * @brief Runs the main game loop
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move the tank
    tank_->move(1.0f, 1.0f);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire a projectile
    projectile_ = tank_->fire();
    std::cout << "Projectile fired from tank\n";
    
    // Move the projectile
    if (projectile_) {
        projectile_->move(1.0f, 1.0f);
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
        
        // Check for collision
        if (projectile_->check_collision(*tank_)) {
            std::cout << "Collision detected!\n";
            score_->update();
            std::cout << "Score updated to " << score_->get_score() << "\n";
        }
    }
    
    std::cout << "Game loop finished.\n";
}