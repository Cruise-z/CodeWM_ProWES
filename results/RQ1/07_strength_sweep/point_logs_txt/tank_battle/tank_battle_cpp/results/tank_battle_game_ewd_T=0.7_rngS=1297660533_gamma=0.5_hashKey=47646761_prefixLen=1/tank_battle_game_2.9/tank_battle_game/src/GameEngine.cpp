#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and score tracking systems.
 */
GameEngine::GameEngine() : tank_(new Tank(0.0f, 0.0f)), 
                           projectile_(nullptr), 
                           score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, firing,
 * projectile movement, collision detection, and score updates.
 */
void GameEngine::run() {
    // Simple game loop for demonstration
    std::cout << "Starting game loop...\n";
    
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    if (projectile_ != nullptr) {
        // Move the projectile
        projectile_->move();
        
        // Check for collision with a target tank (for demo purposes)
        Tank target_tank(2.0f, 0.0f);
        if (projectile_->check_collision(target_tank)) {
            // Update score when tank is hit
            score_->update(1);
            
            std::cout << "Tank hit! Score: " << score_->get_score() << "\n";
        }
    }
    
    std::cout << "Game loop finished.\n";
}