#include "GameEngine.h"
#include <iostream>

void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Initialize game components
    tank.set_position({0, 0});
    projectile.set_position({0, 0});
    
    // Move tank
    tank.move_right();
    tank.move_up();
    
    // Fire projectile
    projectile.move();
    
    // Check collision
    if (projectile.check_collision(tank)) {
        score.update();
        std::cout << "Hit detected! Score: " << score.get_points() << std::endl;
    }
    
    std::cout << "Game loop finished." << std::endl;
}