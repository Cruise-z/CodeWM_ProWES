#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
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
 */
void GameEngine::run() {
    // Initialize game state
    tank_->setPosition(10, 10);
    
    // Main game loop
    for (int i = 0; i < 5; ++i) {
        // Move tank
        tank_->move(10 + i, 10 + i);
        
        // Fire projectile
        if (projectile_ != nullptr) {
            delete projectile_;
        }
        projectile_ = tank_->fire();
        
        // Move projectile
        if (projectile_ != nullptr) {
            projectile_->move(20 + i, 20 + i);
            
            // Check collision
            if (projectile_->checkCollision(*tank_)) {
                score_->update();
            }
        }
        
        // Print game state
        std::cout << "Tank position: (" << tank_->getX() << ", " << tank_->getY() << ")" << std::endl;
        if (projectile_ != nullptr) {
            std::cout << "Projectile position: (" << projectile_->getX() << ", " << projectile_->getY() << ")" << std::endl;
        }
        std::cout << "Score: " << score_->getScore() << std::endl;
        std::cout << "---" << std::endl;
    }
}