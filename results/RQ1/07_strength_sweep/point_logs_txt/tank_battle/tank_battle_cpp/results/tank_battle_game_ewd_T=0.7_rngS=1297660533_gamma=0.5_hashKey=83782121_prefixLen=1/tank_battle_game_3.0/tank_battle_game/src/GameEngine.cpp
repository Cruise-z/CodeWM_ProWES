#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Constructs a new GameEngine object
 * 
 * Initializes all game components including the tank, projectile,
 * and score tracking systems.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(new Projectile()), score_(new Score()) {}

/**
 * @brief Runs the main game loop
 * 
 * Executes the primary game logic cycle, which includes:
 * - Updating tank movement
 * - Handling tank firing
 * - Managing projectile movement
 * - Checking for collisions
 * - Updating the score
 * 
 * The loop continues until the game is explicitly stopped.
 */
void GameEngine::run() {
    // In a real implementation, this would contain the main game loop
    // For this exercise, we'll just demonstrate the orchestration
    
    // Move the tank
    tank_->move();
    
    // Fire the tank
    tank_->fire();
    
    // Move the projectile
    projectile_->move();
    
    // Check for collisions
    if (projectile_->check_collision()) {
        // Update score when collision occurs
        score_->update();
    }
}