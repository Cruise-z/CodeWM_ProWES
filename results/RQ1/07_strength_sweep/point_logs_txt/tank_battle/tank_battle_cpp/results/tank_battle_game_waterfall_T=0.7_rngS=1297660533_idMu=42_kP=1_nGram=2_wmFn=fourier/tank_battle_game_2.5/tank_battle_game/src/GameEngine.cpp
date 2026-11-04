#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(0, 0)),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Run the main game loop
 * 
 * This method starts the game execution and manages the flow until
 * the game ends. It coordinates between tank movements, projectile
 * actions, and score updates.
 */
void GameEngine::run() {
    // Basic game loop - in a real implementation this would contain
    // more sophisticated logic for handling game states, input, etc.
    
    // Move the tank
    tank_->move(1, 0);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
    }
    
    // For this simple implementation, we'll just simulate a collision
    // by updating the score when a projectile exists
    if (projectile_) {
        score_->update();
    }
}