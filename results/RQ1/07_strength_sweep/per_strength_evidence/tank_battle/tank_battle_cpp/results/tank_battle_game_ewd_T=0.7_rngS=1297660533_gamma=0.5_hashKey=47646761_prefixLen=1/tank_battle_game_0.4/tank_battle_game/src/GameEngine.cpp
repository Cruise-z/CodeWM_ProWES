#include "GameEngine.h"
#include <iostream>

GameEngine::GameEngine() : tank(0, 0), score() {}

void GameEngine::run() {
    std::cout << "Game started!\n";
    
    // Move tank
    tank.move_right();
    std::cout << "Tank moved right\n";
    
    // Fire projectile
    auto projectile = tank.fire();
    std::cout << "Projectile fired\n";
    
    // Move projectile
    projectile->move();
    std::cout << "Projectile moved\n";
    
    // Check collision with a target tank at position (10, 10)
    Tank target_tank(10, 10);
    bool hit = projectile->check_collision(target_tank);
    
    if (hit) {
        std::cout << "Hit detected!\n";
        score.update(1);
    } else {
        std::cout << "No hit\n";
    }
    
    std::cout << "Final score: " << score.get_score() << "\n";
}