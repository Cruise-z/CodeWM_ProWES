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
 */
void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Move the tank
    tank_->move(10.0f, 20.0f);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_ != nullptr) {
        projectile_->move();
    }
    
    // Check collision
    if (projectile_ != nullptr) {
        bool hit = projectile_->check_collision(0.0f, 5.0f, 1.0f);
        if (hit) {
            score_->update(100);
        }
    }
    
    std::cout << "Game ended. Final score: " << score_->get_score() << std::endl;
}