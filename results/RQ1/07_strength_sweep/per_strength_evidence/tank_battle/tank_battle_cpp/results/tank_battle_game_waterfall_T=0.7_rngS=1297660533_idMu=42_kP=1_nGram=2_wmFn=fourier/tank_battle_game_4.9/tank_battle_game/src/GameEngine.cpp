#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Initialize game state
    tank_.move(0, 0);
    projectile_ = *tank_.fire();
    
    // Game loop
    for (int i = 0; i < 5; ++i) {
        std::cout << "Game tick " << i << "\n";
        
        // Move tank
        tank_.move(i, i);
        
        // Move projectile
        projectile_.move();
        
        // Check collision
        if (projectile_.check_collision(tank_)) {
            std::cout << "Projectile hit tank!\n";
            score_.update(100);
            break;
        }
    }
    
    std::cout << "Final score: " << score_.get_score() << "\n";
    std::cout << "Game ended.\n";
}