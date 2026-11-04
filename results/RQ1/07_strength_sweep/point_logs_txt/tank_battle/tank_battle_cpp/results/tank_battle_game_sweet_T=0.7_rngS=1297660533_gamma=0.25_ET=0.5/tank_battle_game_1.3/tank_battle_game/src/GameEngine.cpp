#include "GameEngine.h"
#include <iostream>

GameEngine::GameEngine() : tank(), projectile(nullptr), score() {}

void GameEngine::run() {
    std::cout << "Game started\n";
    
    // Move tank
    tank.move(10, 10);
    
    // Fire projectile
    projectile = tank.fire();
    
    if (projectile) {
        // Move projectile
        projectile->move();
        
        // Check collision
        bool collided = projectile->check_collision(100, 100);
        
        if (collided) {
            // Update score
            score.update(100);
        }
    }
    
    std::cout << "Final score: " << score.get_score() << "\n";
    std::cout << "Game ended\n";
}