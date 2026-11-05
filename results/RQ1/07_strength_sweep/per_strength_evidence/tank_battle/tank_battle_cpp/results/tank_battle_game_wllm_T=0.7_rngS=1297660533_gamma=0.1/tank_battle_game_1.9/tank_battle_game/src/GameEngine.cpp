#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

GameEngine::GameEngine()
    : tank_(), projectile_(), score_() {
    // Constructor initializes all game components
}

void GameEngine::run() {
    // Main game loop
    std::cout << "Game started!" << std::endl;
    
    // Example game logic
    tank_.move();
    auto projectile = tank_.fire();
    projectile.move();
    
    // Simple collision check
    if (projectile.check_collision(projectile_)) {
        score_.update(1);
        std::cout << "Hit detected! Score: " << score_.get_score() << std::endl;
    }
    
    std::cout << "Game ended." << std::endl;
}