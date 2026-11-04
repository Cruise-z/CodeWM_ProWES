#include "GameEngine.h"
#include <iostream>

GameEngine::GameEngine()
    : tank_(), projectile_(nullptr), score_() {}

GameEngine::~GameEngine() = default;

void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Move tank
    tank_.move(5, 5);
    std::cout << "Tank moved to position: (" 
              << tank_.get_position().first 
              << ", " 
              << tank_.get_position().second 
              << ")" << std::endl;
    
    // Fire projectile
    projectile_ = tank_.fire();
    if (projectile_) {
        std::cout << "Projectile fired from tank" << std::endl;
        
        // Move projectile
        projectile_->move();
        std::cout << "Projectile moved to position: (" 
                  << projectile_->get_position().first 
                  << ", " 
                  << projectile_->get_position().second 
                  << ")" << std::endl;
        
        // Check collision with tank at same position
        Tank target_tank;
        target_tank.move(0, 1);
        if (projectile_->check_collision(target_tank)) {
            std::cout << "Projectile hit target tank!" << std::endl;
            score_.update(100);
            std::cout << "Score updated to: " << score_.get_score() << std::endl;
        }
    }
    
    std::cout << "Game ended." << std::endl;
}