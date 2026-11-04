#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(new Score()) {
}

/**
 * @brief Run the main game loop
 * 
 * This method controls the flow of the game, including:
 * - Updating tank positions
 * - Handling tank firing
 * - Moving projectiles
 * - Checking for collisions
 * - Updating the score
 */
void GameEngine::run() {
    // Basic game loop - for demonstration purposes only
    // In a real implementation, this would contain proper game loop logic
    std::cout << "Starting game loop..." << std::endl;
    
    // Move the tank
    tank_->move(10.0f, 10.0f);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
    
    // Fire a projectile
    projectile_ = tank_->fire();
    if (projectile_) {
        std::cout << "Projectile fired from tank" << std::endl;
        
        // Move the projectile
        projectile_->move(20.0f, 20.0f);
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
        
        // Simulate collision with another projectile
        Projectile other_projectile(20.0f, 20.0f);
        bool collision = projectile_->check_collision(other_projectile);
        std::cout << "Collision detected: " << (collision ? "yes" : "no") << std::endl;
        
        // Update score if collision occurred
        if (collision) {
            score_->update();
            std::cout << "Score updated. Current score: " << score_->get_score() << std::endl;
        }
    }
    
    std::cout << "Game loop finished." << std::endl;
}