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
    std::cout << "Starting game loop..." << std::endl;
    
    // Example game flow:
    // 1. Move tank
    tank_.move();
    
    // 2. Fire projectile
    Projectile fired_projectile = tank_.fire();
    
    // 3. Move projectile
    fired_projectile.move();
    
    // 4. Check for collisions
    bool collision = fired_projectile.check_collision(projectile_);
    if (collision) {
        // 5. Update score when collision occurs
        score_.update(100);
    }
    
    std::cout << "Game loop completed. Current score: " << score_.get_score() << std::endl;
}