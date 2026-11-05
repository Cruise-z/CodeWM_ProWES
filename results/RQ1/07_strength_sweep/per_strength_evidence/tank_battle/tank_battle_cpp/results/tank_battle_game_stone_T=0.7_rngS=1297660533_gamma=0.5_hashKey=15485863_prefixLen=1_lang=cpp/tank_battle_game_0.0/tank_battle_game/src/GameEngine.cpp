#include "GameEngine.h"
#include <iostream>

GameEngine::GameEngine() : tank_(0, 0), score_() {}

void GameEngine::run() {
    std::cout << "Game started!" << std::endl;
    
    // Move the tank
    tank_.move(10, 10);
    std::cout << "Tank moved to (" << tank_.get_x() << ", " << tank_.get_y() << ")" << std::endl;
    
    // Fire a projectile
    auto projectile = tank_.fire();
    std::cout << "Projectile fired from tank position" << std::endl;
    
    // Move the projectile
    projectile->move();
    std::cout << "Projectile moved to (" << projectile->get_position().first 
              << ", " << projectile->get_position().second << ")" << std::endl;
    
    // Check collision with tank (should be true since they're at same position now)
    bool collision = projectile->check_collision(tank_);
    std::cout << "Collision detected: " << (collision ? "Yes" : "No") << std::endl;
    
    // Update score if collision occurred
    if (collision) {
        score_.update();
        std::cout << "Score updated! Current score: " << score_.get_score() << std::endl;
    }
    
    std::cout << "Game ended!" << std::endl;
}