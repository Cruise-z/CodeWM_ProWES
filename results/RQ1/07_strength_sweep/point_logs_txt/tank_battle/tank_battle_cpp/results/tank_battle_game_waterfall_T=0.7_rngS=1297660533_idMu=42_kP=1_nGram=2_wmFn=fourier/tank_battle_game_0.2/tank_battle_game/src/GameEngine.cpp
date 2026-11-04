#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new Game Engine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Destroy the Game Engine object
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method starts the game execution and manages the game lifecycle,
 * including updating game state, handling user input, and rendering updates.
 */
void GameEngine::run() {
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // If projectile was fired, move it
    if (projectile_ != nullptr) {
        projectile_->move();
        
        // Check for collision
        if (projectile_->check_collision()) {
            // Update score when collision occurs
            score_->update(100);
        }
    }
}