#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new Game Engine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(100, 100)),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Destroy the Game Engine object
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
    std::cout << "Starting game loop..." << std::endl;
    
    // Move tank
    tank_->move(150, 150);
    
    // Fire projectile
    projectile_ = tank_->fire();
    
    // Move projectile
    if (projectile_) {
        projectile_->move(200, 200);
        
        // Check collision
        if (projectile_->check_collision(*tank_)) {
            score_->update();
        }
    }
    
    std::cout << "Game over. Final score: " << score_->get_score() 
              << " (Tanks destroyed: " << score_->get_tanks_destroyed() << ")" << std::endl;
}