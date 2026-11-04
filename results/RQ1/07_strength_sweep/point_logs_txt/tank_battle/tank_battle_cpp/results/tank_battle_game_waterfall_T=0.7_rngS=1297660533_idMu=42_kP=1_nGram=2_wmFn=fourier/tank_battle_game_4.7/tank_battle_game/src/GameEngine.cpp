#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Run the main game loop
 * 
 * This method manages the game lifecycle including:
 * - Updating tank movements
 * - Handling tank firing
 * - Moving projectiles
 * - Checking collisions
 * - Updating the score
 */
void GameEngine::run() {
    // Move the tank
    tank_->move();
    
    // Handle tank firing
    projectile_ = tank_->fire();
    
    // If a projectile was fired, move it
    if (projectile_ != nullptr) {
        projectile_->move();
        
        // Check for collisions
        if (projectile_->check_collision()) {
            // Update score when a collision occurs
            score_->update(100);
        }
    }
}