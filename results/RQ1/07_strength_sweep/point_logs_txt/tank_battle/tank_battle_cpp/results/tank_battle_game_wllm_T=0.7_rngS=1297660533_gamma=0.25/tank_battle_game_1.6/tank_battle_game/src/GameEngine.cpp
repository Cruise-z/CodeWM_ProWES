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
 * which handles updating game entities and managing game flow.
 */
void GameEngine::run() {
    // Initialize game state
    // In a real implementation, this would set up the game world, load assets, etc.
    
    // Example game loop logic
    // For this exercise, we'll just demonstrate the orchestration
    tank_->move(10, 20);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    if (projectile_) {
        projectile_->move();
        // Check collision and update score if needed
        if (projectile_->check_collision()) {
            score_->update(100);
        }
    }
}