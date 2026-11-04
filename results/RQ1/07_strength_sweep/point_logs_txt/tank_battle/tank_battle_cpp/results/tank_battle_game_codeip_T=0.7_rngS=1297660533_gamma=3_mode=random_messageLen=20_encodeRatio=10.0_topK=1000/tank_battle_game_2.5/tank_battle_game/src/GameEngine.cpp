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
    std::cout << "Starting game loop..." << std::endl;
    
    // Move tank
    tank_->move(10.0f, 20.0f);
    
    // Fire projectile
    projectile_ = tank_->fire();
    
    // Move projectile
    if (projectile_) {
        projectile_->move();
        projectile_->move();
        projectile_->move();
        
        // Check collision
        bool hit = projectile_->check_collision(2.0f, 0.0f, 0.5f);
        if (hit) {
            score_->update(100);
        }
    }
    
    std::cout << "Final score: " << score_->get_score() << std::endl;
    std::cout << "Game loop finished." << std::endl;
}