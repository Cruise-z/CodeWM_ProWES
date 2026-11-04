#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Constructs a new GameEngine instance.
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method initializes the game state and then enters the main
 * game loop where it updates game entities and handles user input.
 */
void GameEngine::run() {
    // Initialize game state
    // In a more complex implementation, this might include:
    // - Loading assets
    // - Setting up the game world
    // - Initializing game variables
    
    // Example game loop logic
    // This is a simplified version - in a real game, this would be more complex
    // and likely involve a proper game loop with timing
    
    // Move tank
    tank_->move(10, 10);
    
    // Fire projectile
    projectile_ = tank_->fire();
    
    // Move projectile
    if (projectile_) {
        projectile_->move(5, 5);
    }
    
    // Update score (example)
    score_->update(100);
}