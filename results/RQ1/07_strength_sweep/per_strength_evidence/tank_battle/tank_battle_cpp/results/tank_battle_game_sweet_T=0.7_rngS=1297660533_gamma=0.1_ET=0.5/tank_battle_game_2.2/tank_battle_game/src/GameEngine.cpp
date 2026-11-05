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
    std::cout << "Starting game loop...\n";
    
    // Example of game flow:
    // 1. Move tank
    tank_.move();
    
    // 2. Fire projectile
    Projectile fired_projectile = tank_.fire();
    
    // 3. Move projectile
    fired_projectile.move();
    
    // 4. Check collision
    bool collision = fired_projectile.check_collision(projectile_);
    
    // 5. Update score if collision occurs
    if (collision) {
        score_.update();
    }
    
    std::cout << "Game loop completed.\n";
}