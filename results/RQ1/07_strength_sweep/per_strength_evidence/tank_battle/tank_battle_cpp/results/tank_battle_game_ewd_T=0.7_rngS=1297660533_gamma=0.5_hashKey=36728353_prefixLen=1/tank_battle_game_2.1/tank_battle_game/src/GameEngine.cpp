#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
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
 * This method controls the flow of the game, including:
 * - Updating tank positions
 * - Handling tank firing
 * - Moving projectiles
 * - Checking for collisions
 * - Updating the score
 */
void GameEngine::run() {
    // Example game loop logic
    tank_->move(5);  // Move tank
    
    tank_->fire();   // Fire projectile
    
    // Create projectile if tank fired
    if (projectile_ == nullptr) {
        projectile_ = new Projectile();
    }
    
    // Move projectile
    projectile_->move(10);
    
    // Check for collision
    Tank target_tank;
    target_tank.move(15);  // Position where projectile will hit
    
    if (projectile_->check_collision(target_tank)) {
        score_->update(100);  // Update score on hit
    }
}