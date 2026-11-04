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
    std::cout << "Starting Tank Game..." << std::endl;
    
    // Move tank to a starting position
    tank_->setPosition(10, 10);
    std::cout << "Tank positioned at (" << tank_->getX() << ", " << tank_->getY() << ")" << std::endl;
    
    // Fire a projectile
    projectile_ = tank_->fire();
    if (projectile_) {
        std::cout << "Projectile fired!" << std::endl;
        
        // Move projectile
        projectile_->move(20, 20);
        std::cout << "Projectile moved to (" << projectile_->getX() << ", " << projectile_->getY() << ")" << std::endl;
        
        // Check collision with tank (should be false since they're at different positions)
        bool collision = projectile_->checkCollision(*tank_);
        std::cout << "Collision detected: " << (collision ? "Yes" : "No") << std::endl;
        
        // Update score (this would normally happen when a tank is actually destroyed)
        score_->update();
        std::cout << "Score updated. Current score: " << score_->getScore() << ", Tanks destroyed: " << score_->getTanksDestroyed() << std::endl;
    }
    
    std::cout << "Game ended." << std::endl;
}