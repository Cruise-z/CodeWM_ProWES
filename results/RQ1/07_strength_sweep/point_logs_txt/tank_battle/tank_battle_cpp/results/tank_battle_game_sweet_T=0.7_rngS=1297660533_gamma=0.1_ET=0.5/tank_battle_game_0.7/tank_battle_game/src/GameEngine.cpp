#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(new Score()) {
}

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
 * This method contains the primary game execution logic,
 * including updating game state, handling input, and rendering.
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Example game loop - in a real implementation this would be more complex
    // and handle input, rendering, etc.
    for (int i = 0; i < 5; ++i) {
        // Move the tank
        tank_->move(1.0f, 1.0f);
        
        // Fire a projectile
        projectile_ = tank_->fire().release();
        
        // Move the projectile
        if (projectile_) {
            projectile_->move();
            projectile_->move();
            
            // Check for collisions (this is a simplified example)
            Tank other_tank(10.0f, 10.0f);
            if (projectile_->check_collision(other_tank)) {
                score_->update();
            }
        }
        
        std::cout << "Round " << (i+1) << " completed." << std::endl;
    }
    
    std::cout << "Game over! Final score: " << score_->get_score() << std::endl;
}