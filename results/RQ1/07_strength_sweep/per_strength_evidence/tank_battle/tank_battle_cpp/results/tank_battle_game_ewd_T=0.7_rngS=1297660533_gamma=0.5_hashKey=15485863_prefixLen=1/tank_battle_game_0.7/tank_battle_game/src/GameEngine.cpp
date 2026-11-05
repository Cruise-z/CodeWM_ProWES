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
    std::cout << "Starting game..." << std::endl;
    
    // Move tank
    tank_->move(10, 10);
    std::cout << "Tank moved to (" << tank_->getX() << ", " << tank_->getY() << ")" << std::endl;
    
    // Fire projectile
    projectile_ = tank_->fire();
    if (projectile_) {
        std::cout << "Projectile fired from tank" << std::endl;
        
        // Move projectile
        projectile_->move(20, 20);
        std::cout << "Projectile moved to (" << projectile_->getX() << ", " << projectile_->getY() << ")" << std::endl;
        
        // Check collision
        bool collision = projectile_->checkCollision(*tank_);
        std::cout << "Collision detected: " << (collision ? "yes" : "no") << std::endl;
        
        // Update score if collision occurred
        if (collision) {
            score_->update();
            std::cout << "Score updated. Current score: " << score_->getScore() 
                      << ", Tanks destroyed: " << score_->getTanksDestroyed() << std::endl;
        }
    }
    
    std::cout << "Game ended." << std::endl;
}