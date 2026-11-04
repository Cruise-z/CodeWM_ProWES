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
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method controls the flow of the game, including:
 * - Updating tank positions
 * - Handling tank firing
 * - Moving projectiles
 * - Checking collisions
 * - Updating scores
 */
void GameEngine::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the basic orchestration
    
    // Move the tank
    tank_->move(10.0f, 20.0f);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_ != nullptr) {
        projectile_->move();
        
        // Check for collision (simplified for this example)
        // In a real game, this would check against targets
        bool collided = projectile_->check_collision(100.0f, 100.0f, 10.0f);
        
        if (collided) {
            score_->update(100); // Award points for destruction
        }
    }
}