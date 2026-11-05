#include "GameEngine.h"
#include <iostream>

GameEngine::GameEngine() : tank_(0, 0), score_() {}

void GameEngine::run() {
    std::cout << "Game engine started." << std::endl;
    
    // Move the tank
    tank_.move(10, 10);
    std::cout << "Tank moved to (" << tank_.get_x() << ", " << tank_.get_y() << ")" << std::endl;
    
    // Fire a projectile
    auto projectile = tank_.fire();
    if (projectile) {
        std::cout << "Projectile fired from tank position (" << tank_.get_x() << ", " << tank_.get_y() << ")" << std::endl;
        
        // Move the projectile
        projectile->move(20, 20);
        std::cout << "Projectile moved to (" << projectile->get_x() << ", " << projectile->get_y() << ")" << std::endl;
        
        // Create a target projectile at the same position
        Projectile target_projectile(20, 20);
        std::cout << "Target projectile created at (" << target_projectile.get_x() << ", " << target_projectile.get_y() << ")" << std::endl;
        
        // Check collision
        if (projectile->check_collision(target_projectile)) {
            std::cout << "Collision detected!" << std::endl;
            score_.update(100);
            std::cout << "Score updated to " << score_.get_points() << std::endl;
        }
    }
    
    std::cout << "Game engine finished." << std::endl;
}