#include "GameEngine.h"
#include <iostream>

GameEngine::GameEngine() {
    // Constructor implementation
}

void GameEngine::run() {
    // Run the game loop
    std::cout << "Game started!" << std::endl;
    
    // Move the tank
    tank_.move(10, 10);
    
    // Fire a projectile
    auto projectile = tank_.fire();
    
    // Move the projectile
    if (projectile) {
        projectile->move();
        
        // Check collision
        bool collided = projectile->check_collision(100, 100);
        if (collided) {
            score_.update(100);
        }
    }
    
    std::cout << "Final score: " << score_.get_score() << std::endl;
    std::cout << "Game ended!" << std::endl;
}