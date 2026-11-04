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
 * This method starts the game execution and manages the sequence of
 * operations including tank movement, projectile firing, and collision
 * detection.
 */
void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Move tank
    tank_->move(150, 150);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
    
    // Fire projectile
    projectile_ = tank_->fire(200, 200);
    std::cout << "Projectile fired from tank position" << std::endl;
    
    // Move projectile
    if (projectile_) {
        projectile_->move();
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
        
        // Check collision
        if (projectile_->check_collision()) {
            std::cout << "Projectile collision detected!" << std::endl;
            score_->update(100);
            std::cout << "Score updated. Current score: " << score_->get_score() << std::endl;
        }
    }
    
    std::cout << "Game ended." << std::endl;
}