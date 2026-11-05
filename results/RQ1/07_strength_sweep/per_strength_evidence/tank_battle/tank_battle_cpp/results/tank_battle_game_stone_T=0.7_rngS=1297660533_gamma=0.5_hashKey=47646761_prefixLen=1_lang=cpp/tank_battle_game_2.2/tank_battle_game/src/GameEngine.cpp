#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Move tank
    tank_->move(10.0f, 20.0f);
    
    // Fire projectile
    projectile_ = tank_->fire();
    
    if (projectile_ != nullptr) {
        // Move projectile
        projectile_->move();
        
        // Check collision (simulating a target at position (11, 20))
        if (projectile_->check_collision(11.0f, 20.0f)) {
            // Update score when collision occurs
            score_->update(1);
        }
    }
    
    std::cout << "Final score: " << score_->get_score() << std::endl;
    std::cout << "Game finished." << std::endl;
}