#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(100, 100)),
      projectile_(nullptr),
      score_(new Score()) {}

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
    // Move the tank
    tank_->move(10, 10);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_ != nullptr) {
        projectile_->move();
        
        // Check for collision with tank
        if (projectile_->check_collision(*tank_)) {
            // Update score when collision occurs
            score_->update(100);
            
            // Print score for demonstration
            std::cout << "Score: " << score_->get_score() << std::endl;
        }
    }
}