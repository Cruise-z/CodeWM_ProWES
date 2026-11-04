#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

GameEngine::GameEngine() : tank(nullptr), projectile(nullptr), score(nullptr) {
    // Initialize the game components
    tank = new Tank();
    projectile = nullptr;
    score = new Score();
}

GameEngine::~GameEngine() {
    // Clean up dynamically allocated memory
    delete tank;
    delete projectile;
    delete score;
}

void GameEngine::run() {
    std::cout << "Starting Tank Game...\n";
    
    // Example game loop
    // In a real implementation, this would contain the main game logic
    // For now, we'll demonstrate the basic functionality
    
    // Move the tank
    tank->move(10, 20);
    std::cout << "Tank moved to (" << tank->get_x() << ", " << tank->get_y() << ")\n";
    
    // Fire a projectile
    tank->fire();
    projectile = new Projectile(10, 20, 5, 5);
    std::cout << "Projectile fired from (" << projectile->get_x() << ", " << projectile->get_y() << ")\n";
    
    // Move the projectile
    projectile->move();
    std::cout << "Projectile moved to (" << projectile->get_x() << ", " << projectile->get_y() << ")\n";
    
    // Check collision (simple example)
    bool collision = projectile->check_collision(15, 25, 10, 10);
    std::cout << "Collision detected: " << (collision ? "Yes" : "No") << "\n";
    
    // Update score
    score->update(100);
    std::cout << "Score updated to: " << score->get_score() << "\n";
    
    std::cout << "Game ended.\n";
}