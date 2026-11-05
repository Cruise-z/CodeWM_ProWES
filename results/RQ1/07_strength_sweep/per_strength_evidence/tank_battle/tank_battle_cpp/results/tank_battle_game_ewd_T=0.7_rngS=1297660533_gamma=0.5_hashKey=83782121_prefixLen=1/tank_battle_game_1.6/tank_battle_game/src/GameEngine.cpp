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
      score_(new Score()) {
}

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
 * This method initializes the game and runs the main game loop until
 * the game is over or explicitly stopped.
 */
void GameEngine::run() {
    // Initialize game state
    tank_->setPosition(0.0f, 0.0f);
    projectile_->setPosition(0.0f, 0.0f);
    
    // Main game loop
    while (true) {
        // Move tank
        tank_->move();
        
        // Fire projectile (for demonstration purposes)
        tank_->fire();
        
        // Move projectile
        projectile_->move();
        
        // Check for collisions
        if (projectile_->checkCollision(*tank_)) {
            // Update score when collision occurs
            score_->update();
            
            // Reset projectile position for next shot
            projectile_->setPosition(0.0f, 0.0f);
        }
        
        // Break condition for demo purposes
        // In a real game, this would be replaced with proper game end conditions
        break;
    }
}