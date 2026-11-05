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
 * This method executes the primary game loop which handles:
 * - Tank movement
 * - Tank firing
 * - Projectile movement
 * - Collision detection
 * - Score updates
 */
void GameEngine::run() {
    // In a real implementation, this would contain the main game loop
    // For this exercise, we'll just demonstrate the basic orchestration
    
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    if (tank_->fire()) {
        // Move the projectile
        projectile_->move();
        
        // Check for collisions
        if (projectile_->check_collision()) {
            // Update score when collision occurs
            score_->update(100); // Assuming 100 points for each hit
        }
    }
}