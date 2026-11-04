#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine object
 * 
 * Initializes all game components including the tank, projectile,
 * and scoring system.
 */
GameEngine::GameEngine()
    : tank_(new Tank(100, 100))
    , projectile_(nullptr)
    , score_(new Score()) {
}

/**
 * @brief Runs the main game loop
 * 
 * Executes the primary game loop which handles tank movement,
 * projectile firing, projectile movement, and collision detection.
 * The loop continues until the game is explicitly stopped.
 */
void GameEngine::run() {
    std::cout << "Game started!" << std::endl;
    
    // Main game loop
    for (int i = 0; i < 5; ++i) {  // Simulate 5 game steps for demo
        // Move tank
        tank_->move();
        std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
        
        // Fire projectile every other step
        if (i % 2 == 0) {
            projectile_ = tank_->fire();
            std::cout << "Projectile fired from tank" << std::endl;
        }
        
        // Move projectile if exists
        if (projectile_ != nullptr) {
            projectile_->move();
            std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
            
            // Check collision (simplified)
            if (projectile_->check_collision(150, 100)) {
                std::cout << "Projectile hit target!" << std::endl;
                score_->update(100);
                std::cout << "Score updated to: " << score_->get_points() << std::endl;
                delete projectile_;
                projectile_ = nullptr;
            }
        }
    }
    
    std::cout << "Game ended! Final score: " << score_->get_points() << std::endl;
}