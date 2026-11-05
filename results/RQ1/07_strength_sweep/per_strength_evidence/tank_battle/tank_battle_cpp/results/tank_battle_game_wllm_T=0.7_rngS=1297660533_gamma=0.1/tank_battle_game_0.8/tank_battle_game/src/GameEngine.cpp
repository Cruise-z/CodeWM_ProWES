#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

GameEngine::GameEngine()
    : tank_(0.0f, 0.0f), projectile_(0.0f, 0.0f), score_() {}

void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Example game loop logic
    // In a real implementation, this would contain the main game loop
    // with continuous updates for tank movement, projectile physics, etc.
    
    // For now, we'll just demonstrate the basic interaction
    tank_.move(1.0f, 1.0f);
    auto projectile = tank_.fire();
    
    // Simulate projectile movement and collision
    projectile->move();
    projectile->move();
    
    // In a real implementation, we would check for collisions here
    // and update the score accordingly
    
    std::cout << "Game loop completed.\n";
}