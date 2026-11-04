#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object.
 * 
 * Initializes all game components including the tank, projectiles,
 * and scoring system.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Destroy the GameEngine object.
 * 
 * Cleans up any resources managed by the game engine.
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop.
 * 
 * Executes the game loop which handles tank movement, projectile
 * updates, collision detection, and scoring.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Example game loop logic
    for (int i = 0; i < 5; ++i) {
        // Move the tank
        tank_->move();
        
        // Fire a projectile (for demonstration purposes)
        if (projectile_ != nullptr) {
            delete projectile_;
        }
        projectile_ = tank_->fire();
        
        // Move the projectile
        if (projectile_ != nullptr) {
            projectile_->move();
            
            // Simple collision check (this would be more complex in a real game)
            // For demo, we'll just check if projectile has moved far enough
            if (projectile_->get_x() > 10.0f) {
                // Update score when projectile travels far enough
                score_->update(10);
                std::cout << "Projectile traveled far enough! Score: " << score_->get_score() << "\n";
            }
        }
    }
    
    std::cout << "Game over. Final score: " << score_->get_score() << "\n";
}