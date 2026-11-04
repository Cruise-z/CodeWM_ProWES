#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine object
 * 
 * Initializes all game components including the tank, projectile,
 * and score tracking systems.
 */
GameEngine::GameEngine()
    : tank_(Tank())
    , projectile_(Projectile())
    , score_(Score()) {
}

/**
 * @brief Runs the main game loop
 * 
 * Executes the primary game loop which handles tank movement,
 * projectile firing and movement, and collision detection.
 * The loop continues until the game is explicitly stopped.
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Example game loop - in a real implementation this would be more complex
    // and likely involve a timer or frame rate control
    
    // Move tank
    tank_.move();
    
    // Fire projectile
    if (tank_.fire()) {
        std::cout << "Projectile fired!" << std::endl;
    }
    
    // Move projectile
    projectile_.move();
    
    // Check for collisions
    if (projectile_.check_collision()) {
        std::cout << "Collision detected!" << std::endl;
        score_.update();
    }
    
    std::cout << "Game loop completed." << std::endl;
}