#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() : tank_(new Tank(0, 0)), projectile_(nullptr), score_(new Score()) {}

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
 */
void GameEngine::run() {
    // Initialize the game state
    tank_->move();  // Move the tank
    
    // Fire a projectile from the tank
    projectile_ = new Projectile(tank_->x(), tank_->y(), 1, 1);
    
    // Move the projectile
    projectile_->move();
    
    // Check for collisions
    if (projectile_->check_collision(1, 1)) {
        // Update score when projectile hits target
        score_->update(1);
    }
}