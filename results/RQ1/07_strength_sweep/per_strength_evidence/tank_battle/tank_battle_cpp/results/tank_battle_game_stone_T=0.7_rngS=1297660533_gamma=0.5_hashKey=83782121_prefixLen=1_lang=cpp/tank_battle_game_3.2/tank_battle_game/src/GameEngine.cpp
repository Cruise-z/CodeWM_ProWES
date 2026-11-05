#include "GameEngine.h"
#include <iostream>

GameEngine::GameEngine() = default;

void GameEngine::run() {
    std::cout << "Game started!" << std::endl;
    
    // Example game loop
    for (int i = 0; i < 5; ++i) {
        std::cout << "Game step " << i << std::endl;
        
        // Move tank
        tank_.move(i * 10, i * 10);
        
        // Fire projectile
        auto projectile = tank_.fire(i * 20, i * 20);
        
        // Move projectile
        if (projectile) {
            projectile->move();
            
            // Check collision (this would normally be done with multiple tanks)
            // For simplicity, we'll just print the projectile position
            auto pos = projectile->get_position();
            std::cout << "Projectile at (" << pos.first << ", " << pos.second << ")" << std::endl;
        }
        
        // Update score (example)
        score_.update(10);
        
        std::cout << "Current score: " << score_.get_score() << std::endl;
    }
    
    std::cout << "Game ended! Final score: " << score_.get_score() << std::endl;
}