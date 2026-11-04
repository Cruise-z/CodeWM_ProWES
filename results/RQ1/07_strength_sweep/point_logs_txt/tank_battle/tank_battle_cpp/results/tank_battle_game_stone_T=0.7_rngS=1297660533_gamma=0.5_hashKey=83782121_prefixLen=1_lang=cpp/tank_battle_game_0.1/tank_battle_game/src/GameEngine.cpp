#include "GameEngine.h"
#include <iostream>

GameEngine::GameEngine() {
    // Initialize the game components
}

void GameEngine::run() {
    // Main game loop
    std::cout << "Game started!" << std::endl;
    
    // Move the tank
    tank.move(10, 20);
    
    // Fire a projectile
    projectile = tank.fire();
    
    // Move the projectile
    if (projectile) {
        projectile->move();
        
        // Check collision
        bool collided = projectile->check_collision(10, 21);
        if (collided) {
            // Update score when collision occurs
            score.update(100);
        }
    }
    
    std::cout << "Final score: " << score.get_score() << std::endl;
    std::cout << "Game ended!" << std::endl;
}