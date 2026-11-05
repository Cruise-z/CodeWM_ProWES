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
 * This method initializes the game state and executes the main game loop
 * which handles updating game objects, processing input, and rendering
 * the current game state.
 */
void GameEngine::run() {
    // Initialize game state
    // In a more complex implementation, this might include loading assets,
    // setting up the game world, etc.
    
    // Main game loop
    // For this simplified version, we'll just demonstrate the interaction
    // between components
    
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    tank_->fire();
    
    // Move the projectile
    projectile_->move();
    
    // Check for collisions
    projectile_->check_collision();
    
    // Update score (in a real game, this would happen based on actual events)
    score_->update();
}