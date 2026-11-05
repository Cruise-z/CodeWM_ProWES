#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and scoring system.
 */
GameEngine::GameEngine() : tank_(new Tank(0, 0)), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, projectile
 * firing and movement, collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Move tank to a new position
    tank_->move(5, 5);
    std::cout << "Tank moved to position (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
    
    // Fire a projectile
    projectile_ = tank_->fire();
    std::cout << "Projectile fired from tank position (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
    
    // Move projectile
    if (projectile_) {
        projectile_->move(10, 10);
        std::cout << "Projectile moved to position (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
        
        // Check collision
        bool collision = projectile_->check_collision(tank_->get_x(), tank_->get_y());
        std::cout << "Collision detected: " << (collision ? "Yes" : "No") << std::endl;
        
        // Update score if collision occurs
        if (collision) {
            score_->update();
            std::cout << "Score updated. Current score: " << score_->get_score() << ", Tanks destroyed: " << score_->get_tanks_destroyed() << std::endl;
        }
    }
    
    std::cout << "Game loop finished." << std::endl;
}