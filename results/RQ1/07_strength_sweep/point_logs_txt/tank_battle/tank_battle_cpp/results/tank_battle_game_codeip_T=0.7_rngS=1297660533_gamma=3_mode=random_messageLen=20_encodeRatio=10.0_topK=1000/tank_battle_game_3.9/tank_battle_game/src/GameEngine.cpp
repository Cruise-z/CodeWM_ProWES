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
 */
void GameEngine::run() {
    // Example game loop logic
    // In a real implementation, this would contain the main game loop
    // with updates, rendering, input handling, etc.
    
    // For now, we'll just demonstrate the basic orchestration
    tank_->move(10.0f, 20.0f);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    if (projectile_) {
        projectile_->move();
        
        // Check collision (simplified example)
        Tank enemy_tank(100.0f, 100.0f);
        if (projectile_->check_collision(enemy_tank)) {
            score_->update(100);
        }
    }
}