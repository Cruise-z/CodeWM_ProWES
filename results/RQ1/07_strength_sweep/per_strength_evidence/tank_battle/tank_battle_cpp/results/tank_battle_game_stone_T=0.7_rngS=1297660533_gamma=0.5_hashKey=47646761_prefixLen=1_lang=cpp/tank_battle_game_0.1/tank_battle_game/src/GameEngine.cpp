#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and scoring system.
 */
GameEngine::GameEngine() : tank_(new Tank(0.0f, 0.0f)), 
                           projectile_(nullptr), 
                           score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, projectile
 * firing and movement, and collision detection.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move tank to a new position
    tank_->move(5.0f, 5.0f);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move projectile
    if (projectile_) {
        projectile_->move(5.0f, 5.0f);
    }
    
    // Check collision (this is a simplified test scenario)
    if (projectile_ && tank_) {
        bool collision = projectile_->check_collision(*tank_);
        if (collision) {
            score_->update();
        }
    }
    
    std::cout << "Game loop completed.\n";
}