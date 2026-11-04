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
    // Initialize game state
    tank_->move(0, 0);
    
    // Example game loop - in a real implementation this would be more complex
    // and involve continuous updates, input handling, etc.
    if (tank_->fire()) {
        // Create projectile at tank's position
        projectile_ = new Projectile(tank_->get_position_x(), tank_->get_position_y());
        
        // Move projectile
        projectile_->move();
        
        // Check for collisions
        if (projectile_->check_collision(100, 100)) {
            score_->update(100);
        }
        
        // Clean up projectile
        delete projectile_;
        projectile_ = nullptr;
    }
}