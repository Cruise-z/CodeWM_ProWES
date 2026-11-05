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
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Runs the main game loop
 * 
 * Executes the primary game loop which handles tank movement,
 * projectile firing and movement, and collision detection.
 * The loop continues until the game is explicitly stopped.
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Main game loop
    for (int i = 0; i < 5; ++i) { // Simulate 5 game steps for demonstration
        // Move the tank
        tank_->move();
        
        // Fire projectile (every 2nd step for demo purposes)
        if (i % 2 == 0) {
            projectile_ = tank_->fire().release(); // Release unique_ptr to raw pointer
        }
        
        // Move projectile if exists
        if (projectile_ != nullptr) {
            projectile_->move();
            
            // Check for collision
            if (projectile_->check_collision()) {
                // Update score when collision occurs
                score_->update();
                
                // Clean up projectile after collision
                delete projectile_;
                projectile_ = nullptr;
            }
        }
        
        // Display current game state
        std::cout << "Step " << i << ": Tank at (" 
                  << static_cast<Tank*>(tank_)->get_x_position() << ", " 
                  << static_cast<Tank*>(tank_)->get_y_position() << ")" << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score_->get_score() << std::endl;
}