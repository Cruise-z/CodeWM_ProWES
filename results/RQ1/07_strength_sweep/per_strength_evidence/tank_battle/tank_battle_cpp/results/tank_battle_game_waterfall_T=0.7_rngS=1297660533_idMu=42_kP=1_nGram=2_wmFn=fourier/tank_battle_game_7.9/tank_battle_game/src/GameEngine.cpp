#include "GameEngine.h"
#include <iostream>

GameEngine::GameEngine()
    : tank_(), projectile_(nullptr), score_() {}

GameEngine::~GameEngine() = default;

void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Move the tank
    tank_.move(1.0f, 1.0f);
    
    // Fire a projectile
    projectile_ = tank_.fire();
    
    if (projectile_) {
        // Move the projectile
        projectile_->move();
        
        // Check collision with tank (this is just a demo, in real game you'd have multiple tanks)
        Tank enemy_tank;
        if (projectile_->check_collision(enemy_tank)) {
            score_.update(100);
        }
    }
    
    std::cout << "Game ended. Final score: " << score_.get_score() << std::endl;
}