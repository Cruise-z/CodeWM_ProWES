#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine object.
 * 
 * Initializes all game components including the tank, projectile, and score.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game loop logic that coordinates
 * tank movement, firing, projectile updates, and collision detection.
 */
void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Move tank to a new position
    tank_->move(10, 10);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_) {
        projectile_->move(15, 15);
        
        // Check for collision (simulated)
        Point target_pos(15, 15);
        if (projectile_->check_collision(target_pos)) {
            score_->update(100);
            std::cout << "Hit! Score: " << score_->get_score() << std::endl;
        }
    }
    
    std::cout << "Game ended." << std::endl;
}