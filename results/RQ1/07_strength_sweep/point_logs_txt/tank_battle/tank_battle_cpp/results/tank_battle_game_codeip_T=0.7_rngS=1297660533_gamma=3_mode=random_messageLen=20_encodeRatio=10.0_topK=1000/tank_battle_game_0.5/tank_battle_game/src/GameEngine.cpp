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
    tank_->move(10.0f, 20.0f);
    
    // Fire projectile
    projectile_ = tank_->fire();
    
    if (projectile_) {
        projectile_->move();
        // In a real game, we would check for collisions here
        // For this simple implementation, we'll just update the score
        score_->update(100);
    }
}