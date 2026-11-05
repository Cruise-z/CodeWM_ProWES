#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Constructs a new GameEngine object.
 */
GameEngine::GameEngine()
    : tank_(new Tank(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 */
void GameEngine::run() {
    // Move the tank
    tank_->move(1.0f, 0.0f);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_ != nullptr) {
        projectile_->move();
        
        // Check for collision with a target tank
        Tank target_tank(2.0f, 0.0f);
        if (projectile_->check_collision(target_tank)) {
            // Update score when tank is destroyed
            score_->update();
        }
    }
}