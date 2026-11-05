#include "GameEngine.h"
#include <iostream>

GameEngine::GameEngine() = default;

void GameEngine::run() {
    std::cout << "Game started!" << std::endl;
    
    // Move the tank
    tank_.move(5, 5);
    std::cout << "Tank moved to position (" << tank_.get_x() << ", " << tank_.get_y() << ")" << std::endl;
    
    // Fire a projectile
    auto projectile = tank_.fire(10, 10);
    std::cout << "Projectile fired!" << std::endl;
    
    // Move the projectile
    projectile->move();
    std::cout << "Projectile moved to position (" << projectile->get_position().first 
              << ", " << projectile->get_position().second << ")" << std::endl;
    
    // Check collision
    Tank target_tank(10, 10);
    bool collision = projectile->check_collision(target_tank);
    std::cout << "Collision detected: " << (collision ? "Yes" : "No") << std::endl;
    
    // Update score if collision occurs
    if (collision) {
        score_.update(100);
        std::cout << "Score updated! Current score: " << score_.get_points() << std::endl;
    }
    
    std::cout << "Game ended!" << std::endl;
}