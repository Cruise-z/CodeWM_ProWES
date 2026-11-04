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
 * This method controls the flow of the game, calling appropriate
 * methods on tank, projectile, and score objects to update game state.
 */
void GameEngine::run() {
    // Initialize game state
    tank_->move();
    
    // Simulate firing a projectile
    if (tank_->fire()) {
        projectile_ = new Projectile();
        projectile_->move();
        
        // Check for collisions
        if (projectile_->check_collision()) {
            score_->update(100); // Award points for hit
        }
        
        // Clean up projectile
        delete projectile_;
        projectile_ = nullptr;
    }
}