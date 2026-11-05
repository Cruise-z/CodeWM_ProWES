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
    // including input handling, updating game state, and rendering
    
    // Move the tank
    tank->move(10, 20);
    
    // Fire a projectile
    tank->fire();
    
    // Create a projectile (in a real game, this might be done by the tank)
    projectile = new Projectile(10, 20, 5, 5);
    
    // Move the projectile
    projectile->move();
    
    // Check for collisions (simplified example)
    if (projectile && projectile->check_collision(15, 25, 10, 10)) {
        // Update score when hit
        score->update(100);
    }
    
    // Print current score
    std::cout << "Current Score: " << score->get_score() << "\n";
    
    // Clean up projectile
    delete projectile;
    projectile = nullptr;
    
    std::cout << "Game ended.\n";
}