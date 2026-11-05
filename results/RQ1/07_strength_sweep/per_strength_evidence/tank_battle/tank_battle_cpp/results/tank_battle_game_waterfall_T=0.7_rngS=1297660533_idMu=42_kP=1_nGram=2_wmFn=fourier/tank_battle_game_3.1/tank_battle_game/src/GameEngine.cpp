#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Run the main game loop
 * 
 * This method manages the game lifecycle including:
 * - Tank movement
 * - Tank firing
 * - Projectile movement
 * - Collision detection
 * - Score updates
 */
void GameEngine::run() {
    // Move the tank to a new position
    tank_->move(10.0f, 10.0f);
    
    // Fire a projectile from the tank
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
    }
    
    // Check collision between projectile and tank
    if (projectile_) {
        Tank target_tank;
        target_tank.move(10.0f, 10.0f);
        
        if (projectile_->check_collision(target_tank)) {
            score_->update();
        }
    }
}