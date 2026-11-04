#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine object
 */
GameEngine::GameEngine() {}

/**
 * @brief Runs the main game loop
 * 
 * This method controls the flow of the game, including:
 * - Updating tank movements
 * - Handling tank firing
 * - Moving projectiles
 * - Checking for collisions
 * - Updating the score
 */
void GameEngine::run() {
    // Initialize the game state
    std::cout << "Starting game..." << std::endl;
    
    // Example game loop logic
    // In a real implementation, this would contain the actual game loop
    // with proper timing, input handling, and rendering
    
    // Move tank
    tank_.move(5, 5);
    
    // Fire projectile
    Projectile projectile = tank_.fire();
    
    // Move projectile
    projectile.move(10, 10);
    
    // Check collision
    if (projectile.check_collision(tank_)) {
        score_.update(100);
    }
    
    // Print current score
    std::cout << "Current score: " << score_.get_score() << std::endl;
    
    std::cout << "Game ended." << std::endl;
}