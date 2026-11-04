#include "GameEngine.h"
#include <iostream>

GameEngine::GameEngine() : tank(0, 0), score() {}

void GameEngine::run() {
    std::cout << "Starting game engine...\n";
    
    // Move tank to a new position
    tank.move(10, 10);
    
    // Fire a projectile
    auto projectile = tank.fire();
    
    // Move projectile
    projectile->move();
    
    // Check collision with a target tank at position (15, 15)
    Tank target_tank(15, 15);
    bool collision = projectile->check_collision(target_tank);
    
    if (collision) {
        std::cout << "Collision detected!\n";
        score.update(100);
    } else {
        std::cout << "No collision.\n";
    }
    
    std::cout << "Final score: " << score.get_score() << "\n";
}