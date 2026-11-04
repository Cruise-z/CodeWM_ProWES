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
 * This method controls the overall game flow, including:
 * - Updating tank positions
 * - Handling tank firing
 * - Moving projectiles
 * - Checking collisions
 * - Updating the score
 */
void GameEngine::run() {
    // Example game loop implementation
    // In a real game, this would typically be a while loop
    // that continues until game over conditions are met
    
    // Move the tank
    tank_->move();
    
    // Fire projectile (if tank decides to fire)
    if (tank_->fire()) {
        // Projectile is created and launched by the tank
        // The projectile object is managed by the tank or through a factory
    }
    
    // Move the projectile
    projectile_->move();
    
    // Check for collisions
    if (projectile_->check_collision(*tank_)) {
        // Update score when collision occurs
        score_->update(100); // Example point value
    }
}