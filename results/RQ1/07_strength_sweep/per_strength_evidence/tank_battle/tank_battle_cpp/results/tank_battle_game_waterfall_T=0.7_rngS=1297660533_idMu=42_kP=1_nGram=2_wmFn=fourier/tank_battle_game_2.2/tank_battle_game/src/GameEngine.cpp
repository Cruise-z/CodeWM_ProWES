#include "GameEngine.h"
#include <iostream>

GameEngine::GameEngine() : tank(0, 0), projectile(nullptr), score() {}

void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Move the tank
    tank.move();
    std::cout << "Tank moved to (" << tank.get_x() << ", " << tank.get_y() << ")" << std::endl;
    
    // Fire a projectile
    projectile = tank.fire();
    if (projectile) {
        std::cout << "Projectile fired from (" << projectile->get_x() << ", " << projectile->get_y() << ")" << std::endl;
        
        // Move the projectile
        projectile->move();
        std::cout << "Projectile moved to (" << projectile->get_x() << ", " << projectile->get_y() << ")" << std::endl;
        
        // Check collision (with a dummy target)
        bool collision = projectile->check_collision(10, 10);
        std::cout << "Collision detected: " << (collision ? "yes" : "no") << std::endl;
        
        // Update score if collision occurred
        if (collision) {
            score.update(100);
            std::cout << "Score updated to: " << score.get_points() << std::endl;
        }
    }
    
    std::cout << "Game ended." << std::endl;
}