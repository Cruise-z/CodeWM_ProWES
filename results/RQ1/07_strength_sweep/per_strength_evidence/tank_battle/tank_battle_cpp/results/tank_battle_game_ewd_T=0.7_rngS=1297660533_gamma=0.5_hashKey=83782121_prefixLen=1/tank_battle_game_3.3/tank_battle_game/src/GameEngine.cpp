#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Constructs a new GameEngine instance
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(new Projectile()),
      score_(new Score()) {
}

/**
 * @brief Destroys the GameEngine instance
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
    // In a more complete implementation, this would set up the game world
    
    // Main game loop
    while (true) {
        // Update tank
        tank_->move();
        
        // Fire projectile (in a real game, this might be triggered by input)
        tank_->fire();
        
        // Update projectile
        projectile_->move();
        
        // Check for collisions
        if (projectile_->check_collision()) {
            // Update score when collision occurs
            score_->update();
        }
        
        // Break condition for demo purposes
        // In a real game, this would be replaced with actual game end conditions
        break;
    }
}