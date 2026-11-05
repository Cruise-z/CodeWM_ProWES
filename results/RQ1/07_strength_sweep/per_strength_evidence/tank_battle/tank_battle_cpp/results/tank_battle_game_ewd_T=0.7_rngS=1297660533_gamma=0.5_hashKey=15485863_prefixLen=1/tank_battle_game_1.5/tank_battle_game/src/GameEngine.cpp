#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(), projectile_(), score_() {}

/**
 * @brief Runs the main game loop
 * 
 * This method controls the flow of the game, including:
 * - Updating tank positions
 * - Handling tank firing
 * - Moving projectiles
 * - Checking collisions
 * - Updating the score
 */
void GameEngine::run() {
    // Initialize the game state
    std::cout << "Starting game..." << std::endl;
    
    // Example game loop - in a real implementation this would be more complex
    // and handle input, timing, etc.
    
    // Move the tank
    tank_.move(5, 5);
    std::cout << "Tank moved to position (5, 5)" << std::endl;
    
    // Fire a projectile
    Projectile fired_projectile = tank_.fire();
    std::cout << "Projectile fired from tank" << std::endl;
    
    // Move the projectile
    fired_projectile.move(10, 10);
    std::cout << "Projectile moved to position (10, 10)" << std::endl;
    
    // Check for collision
    bool collision = fired_projectile.check_collision(tank_);
    if (collision) {
        std::cout << "Projectile hit the tank!" << std::endl;
        score_.update(100);
        std::cout << "Score updated to: " << score_.get_score() << std::endl;
    } else {
        std::cout << "No collision detected." << std::endl;
    }
    
    std::cout << "Game ended." << std::endl;
}