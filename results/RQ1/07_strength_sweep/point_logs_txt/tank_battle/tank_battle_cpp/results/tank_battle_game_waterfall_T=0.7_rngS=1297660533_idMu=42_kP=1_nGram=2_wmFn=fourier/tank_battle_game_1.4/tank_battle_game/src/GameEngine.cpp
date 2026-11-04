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
 * Executes the game loop which handles tank movement, firing,
 * projectile movement, and collision detection.
 */
void GameEngine::run() {
    // Move the tank
    tank_->move(10, 10);
    
    // Fire a projectile
    projectile_ = new Projectile(10, 10);
    
    // Move the projectile
    projectile_->move();
    
    // Check for collision
    if (projectile_ != nullptr && tank_ != nullptr) {
        if (projectile_->check_collision(*tank_)) {
            // Update score when projectile hits tank
            score_->update(100);
        }
    }
    
    // Clean up projectile
    delete projectile_;
    projectile_ = nullptr;
}