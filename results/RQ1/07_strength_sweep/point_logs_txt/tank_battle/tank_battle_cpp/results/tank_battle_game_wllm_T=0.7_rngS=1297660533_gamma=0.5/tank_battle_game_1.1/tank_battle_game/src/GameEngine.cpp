#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new Game Engine object
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Destroy the Game Engine object
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method starts the game execution and manages the game lifecycle
 * including updating game state, handling user input, and rendering
 * the game world.
 */
void GameEngine::run() {
    // Example game loop logic
    // In a real implementation, this would contain:
    // 1. Input processing
    // 2. Game state updates
    // 3. Rendering logic
    // 4. Collision detection
    
    // For now, we'll just demonstrate the basic orchestration
    // Move the tank
    tank_->move(10, 20);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
        
        // Check for collisions
        if (projectile_->check_collision(10, 21)) {
            // Update score when collision occurs
            score_->update(100);
        }
    }
}