#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine object.
 * 
 * Initializes all game components including the tank, projectile,
 * and scoring system.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, firing,
 * projectile movement, and collision detection until the game ends.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move the tank
    tank_->move();
    std::cout << "Tank moved to position: " << tank_->get_position() << "\n";
    
    // Fire a projectile
    projectile_ = tank_->fire();
    std::cout << "Projectile fired from tank at position: " << projectile_->get_position() << "\n";
    
    // Move the projectile
    projectile_->move();
    std::cout << "Projectile moved to position: " << projectile_->get_position() << "\n";
    
    // Check for collision (simulated)
    bool collision = projectile_->check_collision(tank_->get_position());
    std::cout << "Collision detected: " << (collision ? "Yes" : "No") << "\n";
    
    // Update score if collision occurs
    if (collision) {
        score_->update(100);
        std::cout << "Score updated to: " << score_->get_score() << "\n";
    }
    
    std::cout << "Game loop completed.\n";
}