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
 * This method initializes the game state and runs the main game loop
 * where all game entities interact with each other.
 */
void GameEngine::run() {
    // Initialize game state
    tank_->move(0.0f, 0.0f);
    
    // Main game loop
    while (true) {
        // Move tank
        tank_->move(10.0f, 20.0f);
        
        // Fire projectile
        projectile_ = tank_->fire();
        
        if (projectile_ != nullptr) {
            // Move projectile
            projectile_->move();
            
            // Check collision
            bool collided = projectile_->check_collision(100.0f, 100.0f);
            
            if (collided) {
                // Update score when collision occurs
                score_->update(100);
            }
        }
        
        // Break condition for demo purposes
        break;
    }
}