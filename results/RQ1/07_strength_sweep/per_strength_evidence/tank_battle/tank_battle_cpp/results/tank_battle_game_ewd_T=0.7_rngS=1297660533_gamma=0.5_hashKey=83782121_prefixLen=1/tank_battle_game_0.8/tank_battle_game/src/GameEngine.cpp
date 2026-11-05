#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and score tracking system.
 */
GameEngine::GameEngine() : tank_(new Tank(0, 0)), 
                           projectile_(nullptr), 
                           score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, projectile
 * firing and movement, and collision detection.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move the tank
    tank_->move();
    std::cout << "Tank moved to position (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire a projectile
    projectile_ = tank_->fire().release(); // Transfer ownership to raw pointer
    std::cout << "Projectile fired from tank position (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
        std::cout << "Projectile moved to position (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
        
        // Check for collision
        if (projectile_->check_collision(*score_)) {
            std::cout << "Collision detected! Score updated.\n";
        }
    }
    
    std::cout << "Final score: " << score_->get_score() << "\n";
    std::cout << "Tanks destroyed: " << score_->get_tanks_destroyed() << "\n";
    
    // Clean up
    delete projectile_;
    delete score_;
    delete tank_;
}