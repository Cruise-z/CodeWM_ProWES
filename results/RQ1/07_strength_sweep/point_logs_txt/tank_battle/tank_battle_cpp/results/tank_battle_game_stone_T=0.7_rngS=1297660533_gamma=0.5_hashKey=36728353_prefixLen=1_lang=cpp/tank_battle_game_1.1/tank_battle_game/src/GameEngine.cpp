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
 * This method orchestrates the game flow by managing tank movements,
 * projectile updates, collision detection, and score tracking.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move tank
    tank_->move(150, 150);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire projectile
    if (tank_->fire()) {
        std::cout << "Projectile fired!\n";
        projectile_ = new Projectile(tank_->get_x(), tank_->get_y(), 10, 10);
    }
    
    // Move projectile
    if (projectile_) {
        projectile_->move();
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
        
        // Check collision
        if (projectile_->check_collision()) {
            std::cout << "Projectile collision detected!\n";
            score_->update(100);
            std::cout << "Score updated. Current score: " << score_->get_score() << "\n";
        }
    }
    
    std::cout << "Game loop finished.\n";
}