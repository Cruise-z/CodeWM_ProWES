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
    // Basic game loop implementation
    std::cout << "Starting game loop...\n";
    
    // Move tank to a starting position
    tank_.move(5, 5);
    
    // Fire a projectile
    auto projectile = tank_.fire();
    
    // Move projectile
    projectile.move();
    
    // Check collision (simulated)
    bool hit = projectile.check_collision(6, 5);
    
    if (hit) {
        score_.update(100);
        std::cout << "Hit detected! Score updated.\n";
    }
    
    std::cout << "Final score: " << score_.get_score() << "\n";
    std::cout << "Game loop ended.\n";
}