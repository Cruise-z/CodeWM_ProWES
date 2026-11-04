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
    std::cout << "Starting game loop...\n";
    
    // Example game loop logic
    tank_->move(10, 0);  // Move tank right
    
    // Fire projectile
    if (tank_->fire(0)) {  // Fire straight ahead
        // Create projectile at tank's position
        projectile_ = new Projectile(tank_->get_x(), tank_->get_y(), 5, 0);
    }
    
    // Move projectile
    if (projectile_) {
        projectile_->move();
        
        // Check collision
        if (projectile_->check_collision(*tank_)) {
            // Update score when collision occurs
            score_->update(100);
            std::cout << "Collision detected! Score: " << score_->get_score() << "\n";
            
            // Clean up projectile after collision
            delete projectile_;
            projectile_ = nullptr;
        }
    }
    
    std::cout << "Game loop finished.\n";
}