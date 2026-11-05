#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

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
 * including tank movement, projectile firing, and collision detection.
 */
void GameEngine::run() {
    // Example game loop implementation
    // In a real game this would contain more complex logic
    tank_->move(10, 20);
    
    // Fire a projectile
    projectile_ = new Projectile(tank_->get_position_x(), tank_->get_position_y());
    
    // Move the projectile
    projectile_->move();
    
    // Check for collision
    Tank target(0, 0);
    if (projectile_->check_collision(target)) {
        score_->update(100);
    }
    
    // Clean up projectile
    delete projectile_;
    projectile_ = nullptr;
}