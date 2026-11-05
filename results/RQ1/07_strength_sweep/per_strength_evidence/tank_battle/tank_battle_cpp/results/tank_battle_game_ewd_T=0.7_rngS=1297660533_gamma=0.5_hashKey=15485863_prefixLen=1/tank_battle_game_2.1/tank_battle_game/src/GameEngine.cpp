#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

GameEngine::GameEngine() : tank(nullptr), projectile(nullptr), score(nullptr) {
    // Initialize the game components
    tank = new Tank(0, 0);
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
    // Main game loop
    std::cout << "Starting game..." << std::endl;
    
    // Move the tank
    tank->move(1, 0);
    std::cout << "Tank moved to (" << tank->get_x() << ", " << tank->get_y() << ")" << std::endl;
    
    // Fire a projectile
    projectile = new Projectile(tank->get_x(), tank->get_y(), 1, 0);
    std::cout << "Projectile fired from (" << projectile->get_x() << ", " << projectile->get_y() << ")" << std::endl;
    
    // Move the projectile
    projectile->move();
    std::cout << "Projectile moved to (" << projectile->get_x() << ", " << projectile->get_y() << ")" << std::endl;
    
    // Check for collision
    if (projectile->check_collision(*tank)) {
        std::cout << "Projectile hit tank!" << std::endl;
        score->update();
        std::cout << "Score updated. Current score: " << score->get_score() << std::endl;
    }
    
    // Clean up projectile
    delete projectile;
    projectile = nullptr;
    
    std::cout << "Game ended." << std::endl;
}