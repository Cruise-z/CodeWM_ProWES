#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() : tank(nullptr), projectile(nullptr), score(nullptr) {
    // Initialize game components
    tank = new Tank(0, 0);  // Start tank at origin
    score = new Score();
}

/**
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() {
    delete tank;
    delete projectile;
    delete score;
}

/**
 * @brief Run the main game loop
 * 
 * This method orchestrates the game flow by calling appropriate methods
 * on the tank, projectile, and score components.
 */
void GameEngine::run() {
    // Example game loop - in a real implementation this would be more complex
    std::cout << "Starting game..." << std::endl;
    
    // Move tank
    tank->move(10, 20);
    std::cout << "Tank moved to (" << tank->get_x() << ", " << tank->get_y() << ")" << std::endl;
    
    // Fire projectile
    projectile = tank->fire(50, 50);
    if (projectile != nullptr) {
        std::cout << "Projectile fired!" << std::endl;
        
        // Move projectile
        projectile->move();
        std::cout << "Projectile moved to (" << projectile->get_x() << ", " << projectile->get_y() << ")" << std::endl;
        
        // Check collision
        if (projectile->check_collision(50, 50)) {
            std::cout << "Projectile hit target!" << std::endl;
            // Update score when projectile hits target
            score->update(100);
            std::cout << "Score updated to: " << score->get_score() << std::endl;
        }
    }
    
    std::cout << "Game ended." << std::endl;
}