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
 * This method controls the overall game execution flow,
 * including tank movement, projectile handling, and scoring.
 */
void GameEngine::run() {
    // Example game loop implementation
    tank_->move();
    tank_->fire();
    projectile_->move();
    if (projectile_->check_collision()) {
        score_->update(100);
    }
}