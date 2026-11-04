#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new Game Engine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(new Projectile()),
      score_(new Score()) {}

/**
 * @brief Destroy the Game Engine object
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
 * until the game ends. It coordinates updates and interactions between
 * the tank, projectiles, and scoring system.
 */
void GameEngine::run() {
    // Initialize game state
    // In a real implementation, this might involve loading assets,
    // setting up the world, etc.
    
    // Main game loop
    while (true) {
        // Update tank
        tank_->move();
        
        // Fire projectile (this could be conditional based on input)
        if (tank_->fire()) {
            // Projectile was fired, create it
            // In a more complex implementation, we might want to manage
            // a collection of active projectiles
        }
        
        // Update projectile
        projectile_->move();
        
        // Check for collisions
        if (projectile_->check_collision()) {
            // Collision detected, update score
            score_->update(100); // Assume 100 points per tank destroyed
        }
        
        // In a real game, we'd have proper exit conditions here
        // For now, we'll break after one iteration to avoid infinite loop
        break;
    }
}