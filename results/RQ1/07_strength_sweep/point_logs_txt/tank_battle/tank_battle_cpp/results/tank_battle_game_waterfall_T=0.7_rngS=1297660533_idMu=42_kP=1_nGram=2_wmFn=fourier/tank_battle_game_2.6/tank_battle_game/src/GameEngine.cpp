#include "GameEngine.h"
#include <iostream>

GameEngine::GameEngine() : tank(0, 0), score() {}

void GameEngine::run() {
    std::cout << "Game engine started." << std::endl;
    
    // Move the tank
    tank.move(10, 10);
    std::cout << "Tank moved to (" << tank.get_x() << ", " << tank.get_y() << ")" << std::endl;
    
    // Fire a projectile
    auto projectile = tank.fire();
    if (projectile) {
        std::cout << "Projectile fired from tank position (" << tank.get_x() << ", " << tank.get_y() << ")" << std::endl;
        
        // Move the projectile
        projectile->move(20, 20);
        std::cout << "Projectile moved to (" << projectile->get_x() << ", " << projectile->get_y() << ")" << std::endl;
        
        // Create another projectile for collision testing
        Projectile target_projectile(20, 20);
        std::cout << "Target projectile at (" << target_projectile.get_x() << ", " << target_projectile.get_y() << ")" << std::endl;
        
        // Check collision
        if (projectile->check_collision(target_projectile)) {
            std::cout << "Collision detected!" << std::endl;
            score.update(100);
            std::cout << "Score updated to: " << score.get_score() << std::endl;
        } else {
            std::cout << "No collision detected." << std::endl;
        }
    }
    
    std::cout << "Game engine finished." << std::endl;
}