#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(new Projectile()), score_(new Score()) {}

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
 * This method orchestrates the game flow by managing tank movement,
 * projectile movement, collision detection, and score updates.
 */
void GameEngine::run() {
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    tank_->fire();
    
    // Move the projectile
    projectile_->move();
    
    // Check for collisions
    if (projectile_->check_collision()) {
        // Update score when projectile hits target
        score_->update(100);
    }
}