#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Constructs a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Runs the main game loop
 */
void GameEngine::run() {
    // Move the tank
    tank_->move();
    
    // Fire projectile if needed
    if (tank_->is_active()) {
        projectile_ = tank_->fire();
    }
    
    // Move projectile if it exists
    if (projectile_ != nullptr && projectile_->is_active()) {
        projectile_->move();
        
        // Check for collision
        projectile_->check_collision();
        
        // Update score if projectile is no longer active (indicating collision)
        if (!projectile_->is_active()) {
            score_->update(true);  // true = hit
        }
    }
}