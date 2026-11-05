#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(100, 100),  // Initialize tank at position (100, 100)
      projectile_(0, 0, 0, 0),  // Initialize projectile at origin with no velocity
      score_()  // Initialize score to 0
{
}

/**
 * @brief Run the main game loop
 * 
 * This method controls the game execution flow, including:
 * - Updating tank positions
 * - Handling tank firing
 * - Moving projectiles
 * - Checking for collisions
 * - Updating the score
 */
void GameEngine::run()
{
    std::cout << "Starting game...\n";
    
    // Example game loop logic
    // In a real implementation, this would be more complex
    // and handle input, timing, etc.
    
    // Move tank
    tank_.move(10, 0);
    std::cout << "Tank moved to (" << tank_.get_x() << ", " << tank_.get_y() << ")\n";
    
    // Fire projectile
    Projectile* projectile = tank_.fire(1, 0);
    if (projectile != nullptr) {
        std::cout << "Projectile fired from tank\n";
        
        // Move projectile
        projectile->move();
        std::cout << "Projectile moved to (" << projectile->get_x() << ", " << projectile->get_y() << ")\n";
        
        // Check collision
        if (projectile->check_collision(tank_)) {
            std::cout << "Collision detected!\n";
            score_.update(100);
            std::cout << "Score updated to: " << score_.get_score() << "\n";
        }
    }
    
    std::cout << "Game ended.\n";
}