#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(100, 100),      // Initialize tank at position (100, 100)
      projectile_(0, 0, 0, 0), // Initialize projectile at origin with no velocity
      score_()               // Initialize score to 0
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
    std::cout << "Starting game loop...\n";
    
    // Move the tank
    tank_.move(10, 0);
    std::cout << "Tank moved to (" << tank_.get_x() << ", " << tank_.get_y() << ")\n";
    
    // Fire a projectile from the tank
    Projectile projectile = tank_.fire();
    std::cout << "Fired projectile from tank at (" << tank_.get_x() << ", " << tank_.get_y() << ")\n";
    
    // Move the projectile
    projectile.move();
    std::cout << "Projectile moved to (" << projectile.get_x() << ", " << projectile.get_y() << ")\n";
    
    // Check for collision
    if (projectile.check_collision(tank_)) {
        std::cout << "Collision detected!\n";
        score_.update(100);
        std::cout << "Score updated to: " << score_.get_score() << "\n";
    } else {
        std::cout << "No collision detected.\n";
    }
    
    std::cout << "Game loop finished.\n";
}