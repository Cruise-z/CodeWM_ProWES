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
 * This method initializes the game state and runs the game loop
 * until the game ends.
 */
void GameEngine::run() {
    // Initialize game state
    tank_->set_position(0, 0);
    
    // Main game loop
    while (true) {
        // Move tank
        tank_->move(10, 10);
        
        // Fire projectile
        projectile_ = tank_->fire(20, 20);
        
        // Move projectile
        if (projectile_) {
            projectile_->move(20, 20);
            
            // Check collision
            Projectile target_projectile;
            target_projectile.set_position(20, 20);
            
            if (projectile_->check_collision(target_projectile)) {
                // Update score when collision occurs
                score_->update(100);
                break; // End game after collision for simplicity
            }
        }
        
        // Break condition to prevent infinite loop in this simple demo
        break;
    }
}