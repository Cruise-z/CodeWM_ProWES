#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(100.0f, 100.0f)),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Run the main game loop
 * 
 * This method initializes the game state and runs the main loop
 * where game entities interact with each other.
 */
void GameEngine::run() {
    std::cout << "Game started\n";
    
    // Move the tank
    tank_->move(10.0f, 0.0f);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire a projectile
    projectile_ = tank_->fire();
    std::cout << "Projectile fired from tank at (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
        
        // Check for collision
        bool collision = projectile_->check_collision(*tank_);
        std::cout << "Collision detected: " << (collision ? "yes" : "no") << "\n";
        
        // Update score if collision occurs
        if (collision) {
            score_->update();
            std::cout << "Score updated. Current score: " << score_->get_score() << "\n";
        }
    }
    
    std::cout << "Game ended\n";
}