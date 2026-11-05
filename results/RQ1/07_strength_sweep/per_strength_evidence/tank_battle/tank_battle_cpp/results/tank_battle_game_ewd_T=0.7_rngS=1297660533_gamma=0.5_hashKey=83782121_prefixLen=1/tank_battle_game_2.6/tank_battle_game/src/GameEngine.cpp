#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Constructs a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(new Projectile()),
      score_(new Score()) {
}

/**
 * @brief Destroys the GameEngine object
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Runs the main game loop
 * 
 * This method initializes the game state and then enters the main
 * game loop where it updates all game components and handles user input.
 */
void GameEngine::run() {
    // Initialize game state
    // In a full implementation, this might involve loading assets, setting up the world, etc.
    
    // Main game loop
    while (true) {
        // Update tank
        tank_->move();
        
        // Fire projectile (in a real game, this might be triggered by user input)
        tank_->fire();
        
        // Update projectile
        projectile_->move();
        
        // Check for collisions
        if (projectile_->check_collision()) {
            // Update score when collision occurs
            score_->update();
        }
        
        // In a real game, this would contain game loop logic like:
        // - Handling user input
        // - Updating game state
        // - Rendering graphics
        // - Managing frame rate
        
        // For this simplified version, we'll break after one iteration
        // In a full implementation, this would run continuously until game end
        break;
    }
}