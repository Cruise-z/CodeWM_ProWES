#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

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
 * This method controls the flow of the game including:
 * - Updating tank positions
 * - Handling tank firing
 * - Moving projectiles
 * - Checking collisions
 * - Updating scores
 */
void GameEngine::run() {
    // Initialize game state
    tank_->setPosition(0, 0);
    
    // Main game loop
    for (int i = 0; i < 10; ++i) {
        // Move tank
        tank_->move(i, i);
        
        // Fire projectile (every 3 iterations)
        if (i % 3 == 0) {
            // Delete previous projectile if exists
            delete projectile_;
            projectile_ = tank_->fire();
        }
        
        // Move projectile if it exists
        if (projectile_) {
            projectile_->move(i+1, i+1);
            
            // Check collision
            if (projectile_->checkCollision(*tank_)) {
                // Update score when collision occurs
                score_->update(100);
                
                // Delete projectile after collision
                delete projectile_;
                projectile_ = nullptr;
            }
        }
        
        // Display current state (for demonstration purposes)
        std::cout << "Tank position: (" << tank_->getX() << ", " << tank_->getY() << ")" << std::endl;
        if (projectile_) {
            std::cout << "Projectile position: (" << projectile_->getX() << ", " << projectile_->getY() << ")" << std::endl;
        }
        std::cout << "Score: " << score_->getScore() << ", Tanks destroyed: " << score_->getTanksDestroyed() << std::endl;
        std::cout << "---" << std::endl;
    }
}