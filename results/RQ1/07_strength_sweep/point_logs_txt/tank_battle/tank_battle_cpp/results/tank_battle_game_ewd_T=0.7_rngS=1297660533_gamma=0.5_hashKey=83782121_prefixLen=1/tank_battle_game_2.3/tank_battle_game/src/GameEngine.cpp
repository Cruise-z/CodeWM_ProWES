#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine object.
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method controls the flow of the game, including updating
 * game state, handling user input, and rendering (if applicable).
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Example game loop logic
    for (int i = 0; i < 5; ++i) {
        // Move the tank
        tank_->move();
        
        // Fire projectile (if tank can fire)
        if (i % 2 == 0) {  // Fire every other iteration
            projectile_ = tank_->fire();
            if (projectile_) {
                // Move projectile
                projectile_->move();
                
                // Check for collision
                if (projectile_->check_collision()) {
                    // Update score when collision occurs
                    score_->update();
                }
            }
        }
        
        // Display current score
        std::cout << "Current score: " << score_->get_score() 
                  << ", Tanks destroyed: " << score_->get_tanks_destroyed() << std::endl;
    }
    
    std::cout << "Game loop ended." << std::endl;
}