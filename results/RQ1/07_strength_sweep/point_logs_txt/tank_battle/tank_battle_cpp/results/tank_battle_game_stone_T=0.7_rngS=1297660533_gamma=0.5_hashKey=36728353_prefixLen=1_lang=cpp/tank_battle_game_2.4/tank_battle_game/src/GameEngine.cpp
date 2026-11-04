#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(new Projectile()),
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
 * This method orchestrates the game execution, calling appropriate
 * methods on tank, projectile, and score components in the correct order.
 */
void GameEngine::run() {
    // Initialize game components
    tank_->move();
    tank_->fire();
    
    // Move projectile
    projectile_->move();
    
    // Check for collisions
    if (projectile_->check_collision()) {
        score_->update(100);
    }
}