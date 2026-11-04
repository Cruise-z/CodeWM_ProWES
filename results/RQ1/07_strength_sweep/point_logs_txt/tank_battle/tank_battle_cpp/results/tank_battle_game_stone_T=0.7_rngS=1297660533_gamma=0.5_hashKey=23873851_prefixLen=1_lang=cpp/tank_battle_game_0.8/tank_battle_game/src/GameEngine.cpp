#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and score systems.
 */
GameEngine::GameEngine()
    : tank_(new Tank(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, projectile
 * firing and movement, collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting tank game..." << std::endl;
    
    // Example game loop - in a real implementation this would be more complex
    // and handle input, timing, etc.
    
    // Move the tank
    tank_->move(5.0f, 5.0f);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
    
    // Fire a projectile
    projectile_ = tank_->fire(10.0f, 10.0f);
    std::cout << "Projectile fired from (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
    
    // Move the projectile
    projectile_->move();
    std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
    
    // Check for collision with a target tank at (10, 10)
    Tank target_tank(10.0f, 10.0f);
    bool hit = projectile_->check_collision(target_tank);
    std::cout << "Collision detected: " << (hit ? "Yes" : "No") << std::endl;
    
    // Update score if collision occurred
    if (hit) {
        score_->update();
        std::cout << "Score updated. Current score: " << score_->get_score() << ", Tanks destroyed: " << score_->get_destroyed_tanks() << std::endl;
    }
    
    std::cout << "Game ended." << std::endl;
}