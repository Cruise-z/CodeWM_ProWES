#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and score tracking system.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(new Projectile()), score_(new Score()) {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, firing,
 * projectile movement, collision detection, and score updates.
 * This method continues until the game is explicitly stopped.
 */
void GameEngine::run() {
    // Example game loop implementation
    // In a real implementation, this would contain the actual game logic
    // and might have conditions to exit the loop
    
    // Move the tank
    tank_->move();
    
    // Fire projectile
    tank_->fire();
    
    // Move the projectile
    projectile_->move();
    
    // Check for collisions
    projectile_->check_collision();
    
    // For demonstration purposes, we'll update score
    // In a real implementation, this would happen based on game events
    score_->update(100);
}