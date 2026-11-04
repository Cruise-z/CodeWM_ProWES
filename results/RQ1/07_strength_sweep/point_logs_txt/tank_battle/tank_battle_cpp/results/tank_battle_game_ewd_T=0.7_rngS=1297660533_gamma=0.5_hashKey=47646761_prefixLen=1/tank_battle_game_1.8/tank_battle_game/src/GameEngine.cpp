#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

GameEngine::GameEngine()
    : tank_(), projectile_(), score_() {
    // Constructor implementation
}

void GameEngine::run() {
    // Simple game loop for demonstration
    std::cout << "Starting game loop...\n";
    
    // Move tank
    tank_.move(10, 10);
    std::cout << "Tank moved to position: (" 
              << tank_.get_position().first 
              << ", " 
              << tank_.get_position().second 
              << ")\n";
    
    // Fire projectile
    auto projectile = tank_.fire();
    std::cout << "Projectile fired from tank position: (" 
              << projectile.get_position().first 
              << ", " 
              << projectile.get_position().second 
              << ")\n";
    
    // Move projectile
    projectile.move();
    std::cout << "Projectile moved to position: (" 
              << projectile.get_position().first 
              << ", " 
              << projectile.get_position().second 
              << ")\n";
    
    // Update score
    score_.update(100);
    std::cout << "Score updated to: " << score_.get_score() << "\n";
    
    std::cout << "Game loop ended.\n";
}