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
 * This method manages the game lifecycle including:
 * - Updating tank positions
 * - Handling tank firing
 * - Moving projectiles
 * - Checking collisions
 * - Updating the score
 */
void GameEngine::run() {
    // Basic game loop - for demonstration purposes
    // In a real implementation, this would contain proper game loop logic
    std::cout << "Starting game loop..." << std::endl;
    
    // Move the tank
    tank_->move(10, 10);
    std::cout << "Tank moved to position (10, 10)" << std::endl;
    
    // Fire a projectile
    projectile_ = tank_->fire();
    std::cout << "Projectile fired from tank" << std::endl;
    
    // Move the projectile
    if (projectile_) {
        projectile_->move(20, 20);
        std::cout << "Projectile moved to position (20, 20)" << std::endl;
    }
    
    // Simulate collision detection
    if (projectile_) {
        Projectile target(20, 20);
        bool collision = projectile_->check_collision(target);
        if (collision) {
            std::cout << "Collision detected!" << std::endl;
            score_->update();
            std::cout << "Score updated" << std::endl;
        }
    }
    
    std::cout << "Game loop finished." << std::endl;
}