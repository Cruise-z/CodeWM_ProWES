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
    
    // Example of game logic execution
    // In a real implementation, this would contain the actual game loop
    // with continuous updates, input handling, rendering, etc.
    
    // Move the tank
    tank_.move(1.0f, 0.0f);
    
    // Fire a projectile
    Projectile fired_projectile = tank_.fire();
    
    // Move the projectile
    fired_projectile.move();
    
    // Check for collisions (simplified example)
    if (projectile_.check_collision(fired_projectile)) {
        score_.update(100);
        std::cout << "Collision detected! Score updated." << std::endl;
    }
    
    std::cout << "Current score: " << score_.get_score() << std::endl;
    std::cout << "Game ended." << std::endl;
}