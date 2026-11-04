#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move tank to a new position
    tank_->move(10, 10);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    if (projectile_) {
        // Move projectile
        projectile_->move();
        
        // Check collision with target at (10,10)
        if (projectile_->check_collision(10, 10)) {
            // Update score when projectile hits target
            score_->update(100);
        }
    }
    
    std::cout << "Final score: " << score_->get_score() << "\n";
}