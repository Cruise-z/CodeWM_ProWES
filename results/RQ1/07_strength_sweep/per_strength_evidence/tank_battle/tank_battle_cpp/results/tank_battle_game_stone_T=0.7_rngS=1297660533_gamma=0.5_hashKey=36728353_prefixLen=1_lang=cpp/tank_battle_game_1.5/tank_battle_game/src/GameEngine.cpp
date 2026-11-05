#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() : tank_(new Tank(100, 100)), 
                           projectile_(nullptr), 
                           score_(new Score()) {}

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
 * This method controls the overall game flow, including:
 * - Updating tank positions
 * - Handling tank firing
 * - Moving projectiles
 * - Checking collisions
 * - Updating the score
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Example game loop logic
    // In a real implementation, this would be more complex
    // and handle input, timing, etc.
    
    // Move tank
    tank_->move(150, 150);
    
    // Fire projectile
    projectile_ = tank_->fire(200, 200);
    
    // Move projectile
    if (projectile_) {
        projectile_->move();
        
        // Check collision
        if (projectile_->check_collision()) {
            // Update score when projectile collides
            score_->update(100);
            std::cout << "Projectile hit! Score: " << score_->get_score() << std::endl;
            
            // Clean up projectile
            delete projectile_;
            projectile_ = nullptr;
        }
    }
    
    std::cout << "Game loop finished." << std::endl;
}