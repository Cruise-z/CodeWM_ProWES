#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and score tracking systems.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(new Projectile()), score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles updates to game state,
 * input processing, and rendering. The loop continues until the game
 * is explicitly stopped or a game over condition is met.
 */
void GameEngine::run() {
    // Initialize game components
    tank_->move();
    tank_->fire();
    projectile_->move();
    projectile_->check_collision();
    score_->update();
    
    // Main game loop would go here in a full implementation
    // For this minimal version, we just perform the basic operations
}