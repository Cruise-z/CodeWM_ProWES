#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine object
 * 
 * Initializes all game components including the tank, projectile,
 * and scoring system.
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Runs the main game loop
 * 
 * Executes the primary game loop which handles tank movement,
 * projectile firing and movement, and collision detection.
 * The loop continues until the game is explicitly stopped.
 */
void GameEngine::run() {
    std::cout << "Game started!" << std::endl;
    
    // Main game loop
    while (true) {
        // Move the tank
        tank_->move();
        
        // Fire projectile (for demonstration purposes)
        projectile_ = tank_->fire().release(); // Release ownership to raw pointer
        
        if (projectile_) {
            // Move the projectile
            projectile_->move();
            
            // Check for collision
            if (projectile_->check_collision()) {
                // Update score when collision occurs
                score_->update();
                
                // Clean up projectile
                delete projectile_;
                projectile_ = nullptr;
            }
        }
        
        // For demo purposes, break after one iteration
        break;
    }
    
    std::cout << "Game ended!" << std::endl;
}