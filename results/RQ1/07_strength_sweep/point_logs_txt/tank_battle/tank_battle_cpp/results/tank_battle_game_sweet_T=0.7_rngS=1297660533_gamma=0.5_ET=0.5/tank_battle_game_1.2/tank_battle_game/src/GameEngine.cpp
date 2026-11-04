#include "GameEngine.h"
#include <iostream>

void GameEngine::run() {
    std::cout << "Game started!\n";
    
    // Move tank
    tank.move(10, 10);
    
    // Fire projectile
    projectile = tank.fire();
    
    if (projectile) {
        // Move projectile
        projectile->move(5, 5);
        
        // Check collision
        bool hit = projectile->check_collision(15, 15);
        if (hit) {
            score.update(100);
        }
    }
    
    std::cout << "Final score: " << score.get_score() << "\n";
    std::cout << "Game ended!\n";
}