#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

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
 * This method initializes the game state and runs the primary game loop
 * which handles updating all game entities and checking for collisions.
 */
void GameEngine::run() {
    // Initialize game state
    tank_->move(0, 0);
    
    // Fire a projectile from the tank
    projectile_ = tank_->fire();
    
    // Main game loop
    for (int i = 0; i < 10; ++i) {
        if (projectile_ != nullptr) {
            projectile_->move();
            
            // Check for collision with target at (5, 0)
            if (projectile_->check_collision(5, 0)) {
                score_->update(100);
                break;
            }
        }
    }
}