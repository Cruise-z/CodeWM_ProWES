#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

GameEngine::GameEngine()
    : tank_(), projectile_(), score_() {}

void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Initialize game objects
    tank_.setPosition(0, 0);
    projectile_.setPosition(0, 0);
    
    // Main game loop
    for (int i = 0; i < 5; ++i) {
        std::cout << "Game step " << i + 1 << std::endl;
        
        // Move tank
        tank_.move();
        
        // Fire projectile
        tank_.fire();
        
        // Move projectile
        projectile_.move();
        
        // Check collision
        if (projectile_.check_collision(tank_)) {
            std::cout << "Collision detected!" << std::endl;
            score_.update();
        }
    }
    
    std::cout << "Final score: " << score_.get_score() << std::endl;
    std::cout << "Game ended." << std::endl;
}