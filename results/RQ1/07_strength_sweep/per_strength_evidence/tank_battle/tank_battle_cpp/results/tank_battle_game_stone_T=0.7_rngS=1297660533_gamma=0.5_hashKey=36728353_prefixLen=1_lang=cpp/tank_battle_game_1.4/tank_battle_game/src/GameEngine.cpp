#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(100, 100)),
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
 * This method controls the overall flow of the game, including:
 * - Updating tank positions
 * - Handling tank firing
 * - Moving projectiles
 * - Checking for collisions
 * - Updating the score
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Example game loop logic
    // In a real implementation, this would be a proper game loop with timing
    for (int i = 0; i < 5; ++i) {
        // Move tank
        tank_->move(150 + i * 10, 100 + i * 5);
        
        // Fire projectile (every 2 iterations)
        if (i % 2 == 0) {
            // Delete previous projectile if exists
            delete projectile_;
            projectile_ = tank_->fire(300, 200);
        }
        
        // Move projectile if exists
        if (projectile_ != nullptr) {
            projectile_->move();
            
            // Check collision
            if (projectile_->check_collision()) {
                // Update score when collision occurs
                score_->update(100);
                std::cout << "Collision detected! Score: " << score_->get_score() << std::endl;
                
                // Delete projectile after collision
                delete projectile_;
                projectile_ = nullptr;
            }
        }
        
        std::cout << "Tank position: (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
        if (projectile_) {
            std::cout << "Projectile position: (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
        }
        std::cout << "Current score: " << score_->get_score() << std::endl;
        std::cout << "---" << std::endl;
    }
    
    std::cout << "Game over! Final score: " << score_->get_score() << std::endl;
}