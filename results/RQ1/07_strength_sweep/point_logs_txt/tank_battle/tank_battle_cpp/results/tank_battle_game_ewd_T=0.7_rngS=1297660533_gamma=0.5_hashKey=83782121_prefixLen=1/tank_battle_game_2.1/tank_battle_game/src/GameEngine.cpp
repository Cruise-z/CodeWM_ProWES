#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Constructs a new GameEngine instance
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(new Projectile()),
      score_(new Score()) {}

/**
 * @brief Runs the main game loop
 * 
 * This method controls the overall flow of the game, including:
 * - Updating tank positions
 * - Handling tank firing
 * - Moving projectiles
 * - Checking for collisions
 * - Updating the score
 */
void GameEngine::run() {
    // Initialize game objects
    tank_->move();
    tank_->fire();
    
    // Move projectile
    projectile_->move();
    
    // Check for collisions
    if (projectile_->check_collision()) {
        score_->update();
    }
}