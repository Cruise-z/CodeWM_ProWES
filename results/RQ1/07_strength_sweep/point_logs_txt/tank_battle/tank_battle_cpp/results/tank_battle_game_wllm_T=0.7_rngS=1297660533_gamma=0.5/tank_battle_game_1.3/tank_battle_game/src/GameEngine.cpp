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
    
    // Move the tank
    tank_->move(10.0f, 10.0f);
    
    // Fire a projectile
    Position fire_pos = tank_->fire();
    
    // Create projectile at tank's position
    projectile_ = new Projectile(fire_pos.x, fire_pos.y);
    
    // Move the projectile
    projectile_->move();
    
    // Check for collisions
    if (projectile_ != nullptr) {
        bool collided = projectile_->check_collision(0.0f, 1.0f);
        if (collided) {
            score_->update(100);
        }
    }
    
    std::cout << "Final score: " << score_->get_score() << std::endl;
    std::cout << "Game loop finished." << std::endl;
}