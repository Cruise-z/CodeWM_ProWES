#include "GameEngine.h"
#include <iostream>

GameEngine::GameEngine() : tank(0, 0), score() {}

void GameEngine::run() {
    std::cout << "Game engine initialized.\n";
    
    // Example game loop
    for (int i = 0; i < 3; ++i) {
        std::cout << "Game step " << i + 1 << "\n";
        
        // Move tank
        tank.move(i * 10, i * 10);
        std::cout << "Tank moved to (" << tank.get_x() << ", " << tank.get_y() << ")\n";
        
        // Fire projectile
        auto projectile = tank.fire();
        if (projectile) {
            std::cout << "Projectile fired from tank position\n";
            
            // Move projectile
            projectile->move();
            std::cout << "Projectile moved to (" << projectile->get_x() << ", " << projectile->get_y() << ")\n";
            
            // Check collision (this is just an example, normally you'd have multiple tanks)
            Tank target_tank(100, 100);
            if (projectile->check_collision(target_tank)) {
                std::cout << "Collision detected!\n";
                score.update(100);
                std::cout << "Score updated to " << score.get_score() << "\n";
            }
        }
    }
    
    std::cout << "Final score: " << score.get_score() << "\n";
}