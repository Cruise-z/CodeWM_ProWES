#include "GameEngine.h"
#include <iostream>

GameEngine::GameEngine() : tank(0, 0), score(0) {}

void GameEngine::run() {
    // Basic game loop - for demonstration purposes
    // In a real implementation, this would contain game logic
    // and handle input, updates, and rendering
    
    std::cout << "Game engine started" << std::endl;
    
    // Move the tank
    tank.move(10, 10);
    std::cout << "Tank moved to (" << tank.get_x() << ", " << tank.get_y() << ")" << std::endl;
    
    // Fire a projectile
    auto projectile = tank.fire();
    std::cout << "Projectile fired from tank position (" 
              << tank.get_x() << ", " << tank.get_y() << ")" << std::endl;
    
    // Move the projectile
    projectile->move(20, 20);
    std::cout << "Projectile moved to (" << projectile->get_x() << ", " << projectile->get_y() << ")" << std::endl;
    
    // Check collision (this is just a demo, in real game you'd have more complex collision logic)
    Projectile target_projectile(20, 20);
    bool collision = projectile->check_collision(target_projectile);
    std::cout << "Collision detected: " << (collision ? "Yes" : "No") << std::endl;
    
    // Update score if collision occurred
    if (collision) {
        score.update();
        std::cout << "Score updated. Current score: " << score.get_score() << std::endl;
    }
}