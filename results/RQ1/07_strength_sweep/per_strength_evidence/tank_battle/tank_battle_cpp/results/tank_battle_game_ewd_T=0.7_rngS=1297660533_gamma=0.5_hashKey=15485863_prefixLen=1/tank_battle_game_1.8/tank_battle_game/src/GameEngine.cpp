#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

GameEngine::GameEngine() : tank(nullptr), projectile(nullptr), score(nullptr) {
    // Initialize the game components
    tank = new Tank(0, 0);  // Default tank position
    projectile = nullptr;   // No projectile initially
    score = new Score();    // Initialize score
}

GameEngine::~GameEngine() {
    // Clean up dynamically allocated memory
    delete tank;
    delete projectile;
    delete score;
}

void GameEngine::run() {
    std::cout << "Game started!" << std::endl;
    
    // Example game loop logic
    // In a real implementation, this would contain the main game loop
    // with continuous updates, input handling, rendering, etc.
    
    // Move tank
    tank->move(1, 0);
    std::cout << "Tank moved to (" << tank->get_x() << ", " << tank->get_y() << ")" << std::endl;
    
    // Fire projectile
    projectile = new Projectile(tank->get_x(), tank->get_y());
    projectile->move();
    std::cout << "Projectile fired to (" << projectile->get_x() << ", " << projectile->get_y() << ")" << std::endl;
    
    // Check collision and update score
    Tank target_tank(0, 1);  // Simulate a target tank
    if (projectile->check_collision(target_tank)) {
        score->update();
        std::cout << "Hit! Score: " << score->get_score() << std::endl;
    }
    
    // Cleanup
    delete projectile;
    projectile = nullptr;
    
    std::cout << "Game ended." << std::endl;
}