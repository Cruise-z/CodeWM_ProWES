#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(0, 0)),
      projectile_(nullptr),
      score_(new Score()) {
}

/**
 * @brief Run the main game loop
 * 
 * Executes the game loop which handles tank movements, projectile updates,
 * collision detection, and score updates until the game ends.
 */
void GameEngine::run() {
    // Initialize game state
    std::cout << "Starting tank game..." << std::endl;
    
    // Example game loop - in a real implementation this would be more complex
    // and handle user input, timing, etc.
    for (int i = 0; i < 5; ++i) {
        // Move tank
        tank_->move(i * 10, i * 10);
        std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
        
        // Fire projectile
        if (projectile_ != nullptr) {
            delete projectile_;
        }
        projectile_ = tank_->fire();
        std::cout << "Projectile fired from tank" << std::endl;
        
        // Move projectile
        if (projectile_ != nullptr) {
            projectile_->move_by(5, 5);
            std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
            
            // Check collision (simplified for demo)
            Tank target_tank(50, 50);
            if (projectile_->check_collision(target_tank)) {
                std::cout << "Collision detected!" << std::endl;
                score_->update(100);
                std::cout << "Score updated to: " << score_->get_score() << std::endl;
            }
        }
    }
    
    // Clean up
    if (projectile_ != nullptr) {
        delete projectile_;
        projectile_ = nullptr;
    }
    
    std::cout << "Game ended. Final score: " << score_->get_score() << std::endl;
}