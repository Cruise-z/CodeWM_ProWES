#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

GameEngine::GameEngine() : tank(nullptr), projectile(nullptr), score(nullptr) {
    // Initialize the game components
    tank = new Tank(0, 0);  // Create tank at position (0, 0)
    projectile = nullptr;   // No projectile initially
    score = new Score();    // Initialize score to 0
}

GameEngine::~GameEngine() {
    // Clean up dynamically allocated memory
    delete tank;
    delete projectile;
    delete score;
}

void GameEngine::run() {
    std::cout << "Starting Tank Game..." << std::endl;
    
    // Example game loop logic
    // In a real implementation, this would contain the main game loop
    // with updates, rendering, input handling, etc.
    
    // Move tank
    tank->move(1, 0);
    std::cout << "Tank moved to (" << tank->get_x() << ", " << tank->get_y() << ")" << std::endl;
    
    // Fire projectile
    projectile = new Projectile(tank->get_x(), tank->get_y());
    std::cout << "Projectile fired from (" << projectile->get_x() << ", " << projectile->get_y() << ")" << std::endl;
    
    // Move projectile
    projectile->move();
    std::cout << "Projectile moved to (" << projectile->get_x() << ", " << projectile->get_y() << ")" << std::endl;
    
    // Check collision
    Tank target_tank(0, 2);
    if (projectile->check_collision(target_tank)) {
        std::cout << "Projectile hit target tank!" << std::endl;
        score->update();
        std::cout << "Score updated. Current score: " << score->get_score() << std::endl;
    }
    
    // Cleanup projectile
    delete projectile;
    projectile = nullptr;
    
    std::cout << "Game ended." << std::endl;
}