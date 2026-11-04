#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 * 
 * Initializes all game components including the tank, projectile, and score.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(new Projectile(0.0f, 0.0f)), score_(new Score()) {
}

/**
 * @brief Destroy the GameEngine object
 * 
 * Cleans up any resources held by the game components.
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * Executes the game loop which handles tank movement, firing,
 * projectile movement, collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Example game loop - in a real implementation this would be more complex
    // and likely involve a proper game loop with timing
    for (int i = 0; i < 5; ++i) {
        // Move the tank
        tank_->move();
        
        // Fire projectile (every other iteration for demo purposes)
        if (i % 2 == 0) {
            tank_->fire();
        }
        
        // Move the projectile if it exists
        if (projectile_->is_active()) {
            projectile_->move();
            
            // Check for collisions
            if (projectile_->check_collision()) {
                // Update score when projectile hits something
                score_->update(100);
                std::cout << "Hit detected! Score: " << score_->get_score() << std::endl;
            }
        }
        
        std::cout << "Tank position: (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
        std::cout << "Projectile position: (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
        std::cout << "Current score: " << score_->get_score() << std::endl;
        std::cout << "---" << std::endl;
    }
    
    std::cout << "Game loop ended." << std::endl;
}