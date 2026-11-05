#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Initialize game state
    tank_.move(0, 0);
    projectile_ = nullptr;
    
    // Game loop
    for (int i = 0; i < 10; ++i) {
        // Move tank
        tank_.move(i, i);
        
        // Fire projectile every 2 iterations
        if (i % 2 == 0) {
            projectile_ = tank_.fire();
        }
        
        // Move projectile if exists
        if (projectile_ != nullptr) {
            projectile_.get()->move();
            
            // Check collision with tank (for demonstration purposes)
            Tank target_tank;
            target_tank.move(0, 1);
            if (projectile_.get()->check_collision(target_tank)) {
                score_.update(100);
            }
        }
        
        std::cout << "Iteration " << i << ": Tank at (" 
                  << tank_.get_position().first << ", " 
                  << tank_.get_position().second << "), "
                  << "Score: " << score_.get_score() << "\n";
    }
    
    std::cout << "Game ended. Final score: " << score_.get_score() << "\n";
}