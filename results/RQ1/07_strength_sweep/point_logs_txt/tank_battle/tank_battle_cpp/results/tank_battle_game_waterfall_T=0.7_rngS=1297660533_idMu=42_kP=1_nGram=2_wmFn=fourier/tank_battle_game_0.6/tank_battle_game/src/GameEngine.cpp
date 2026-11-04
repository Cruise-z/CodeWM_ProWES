#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and score systems.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, firing,
 * projectile updates, and collision detection until the game ends.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_ != nullptr) {
        projectile_->move();
        
        // Check for collisions
        if (projectile_->check_collision()) {
            // Update score when collision occurs
            score_->update(100);
        }
    }
    
    std::cout << "Game loop completed. Current score: " << score_->get_score() << "\n";
}