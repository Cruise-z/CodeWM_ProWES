#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

GameEngine::GameEngine()
    : tank_(new Tank(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(new Score()) {}

void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move tank to a new position
    tank_->move(5.0f, 5.0f);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move projectile
    if (projectile_) {
        projectile_->move_by(1.0f, 1.0f);
    }
    
    // Check collision (this would normally be in a more complex game loop)
    if (projectile_) {
        bool collision = projectile_->check_collision(*tank_);
        if (collision) {
            score_->update();
        }
    }
    
    std::cout << "Game finished. Score: " << score_->get_score() << "\n";
}