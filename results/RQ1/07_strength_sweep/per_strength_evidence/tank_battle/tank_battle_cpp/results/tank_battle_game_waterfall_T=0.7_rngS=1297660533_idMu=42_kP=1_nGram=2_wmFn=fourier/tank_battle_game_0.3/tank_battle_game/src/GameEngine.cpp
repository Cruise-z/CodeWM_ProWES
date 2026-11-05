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
 * This method starts the game execution and manages the game lifecycle,
 * including updating game state, handling user input, and rendering updates.
 */
void GameEngine::run() {
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // If projectile was fired, move it and check for collisions
    if (projectile_ != nullptr) {
        projectile_->move();
        bool collided = projectile_->check_collision();
        
        // If collision occurred, update the score
        if (collided) {
            score_->update(100);  // Award points for destroying a tank
        }
    }
}