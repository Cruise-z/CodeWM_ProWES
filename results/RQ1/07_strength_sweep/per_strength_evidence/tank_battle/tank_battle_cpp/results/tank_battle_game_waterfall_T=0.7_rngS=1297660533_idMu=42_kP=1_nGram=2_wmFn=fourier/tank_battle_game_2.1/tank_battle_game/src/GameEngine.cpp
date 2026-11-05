#include "GameEngine.h"
#include <iostream>

GameEngine::GameEngine() : tank_(), score_() {}

void GameEngine::run() {
    std::cout << "Game engine started." << std::endl;
    
    // Move the tank to a new position
    tank_.move(5, 5);
    std::cout << "Tank moved to position (" << tank_.get_x() << ", " << tank_.get_y() << ")" << std::endl;
    
    // Fire a projectile
    auto projectile = tank_.fire();
    std::cout << "Projectile fired from tank position (" << tank_.get_x() << ", " << tank_.get_y() << ")" << std::endl;
    
    // Move the projectile
    projectile->move(10, 10);
    std::cout << "Projectile moved to position (" << projectile->get_position().first 
              << ", " << projectile->get_position().second << ")" << std::endl;
    
    // Check collision with a target at (10, 10)
    bool collision = projectile->check_collision(10, 10);
    std::cout << "Collision detected: " << (collision ? "Yes" : "No") << std::endl;
    
    // Update score if collision occurred
    if (collision) {
        score_.update(100);
        std::cout << "Score updated. Current score: " << score_.get_score() << std::endl;
    }
    
    std::cout << "Game engine finished." << std::endl;
}