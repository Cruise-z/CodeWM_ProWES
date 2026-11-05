#include "GameEngine.h"
#include <iostream>

void GameEngine::run() {
    // Initialize game state
    std::cout << "Starting game..." << std::endl;
    
    // Move tank to a starting position
    tank.move(10.0f, 10.0f);
    std::cout << "Tank moved to position (10, 10)" << std::endl;
    
    // Fire a projectile
    auto projectile = tank.fire();
    std::cout << "Projectile fired from tank" << std::endl;
    
    // Move projectile
    if (projectile) {
        projectile->move(15.0f, 15.0f);
        std::cout << "Projectile moved to position (15, 15)" << std::endl;
        
        // Check collision with tank (at position 10, 10)
        // This should return false since projectile is at (15, 15) and tank is at (10, 10)
        Tank target_tank;
        target_tank.move(10.0f, 10.0f);
        
        if (projectile->check_collision(target_tank)) {
            std::cout << "Projectile hit the tank!" << std::endl;
            score.update(100);
            std::cout << "Score updated to: " << score.get_score() << std::endl;
        } else {
            std::cout << "Projectile missed the tank." << std::endl;
        }
    }
    
    std::cout << "Game ended." << std::endl;
}