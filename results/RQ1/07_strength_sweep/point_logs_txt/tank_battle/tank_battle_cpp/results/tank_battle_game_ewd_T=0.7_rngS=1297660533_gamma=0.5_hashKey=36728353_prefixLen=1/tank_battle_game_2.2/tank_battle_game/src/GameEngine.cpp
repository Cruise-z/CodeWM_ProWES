#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(new Projectile()), score_(new Score()) {}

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
    // Example game loop logic
    tank_->move(5);  // Move tank
    int fire_position = tank_->fire();  // Fire projectile
    projectile_->move(fire_position);  // Move projectile
    
    // Check for collision
    if (projectile_->check_collision(*tank_)) {
        score_->update(100);  // Update score when tank is hit
    }
}