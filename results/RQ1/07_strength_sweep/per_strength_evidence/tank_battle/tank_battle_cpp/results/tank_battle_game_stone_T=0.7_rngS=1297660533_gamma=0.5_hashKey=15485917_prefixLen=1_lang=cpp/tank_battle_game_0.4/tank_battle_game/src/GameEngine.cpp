#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

GameEngine::GameEngine() : tank_(new Tank()), projectile_(new Projectile()), score_(new Score()) {}

GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Initialize game components
    tank_->move();
    tank_->fire();
    
    // Simulate projectile movement and collision
    projectile_->move();
    if (projectile_->check_collision()) {
        score_->update(100); // Award points for destroying a tank
    }
    
    std::cout << "Current score: " << score_->get_score() << std::endl;
    std::cout << "Game loop completed." << std::endl;
}