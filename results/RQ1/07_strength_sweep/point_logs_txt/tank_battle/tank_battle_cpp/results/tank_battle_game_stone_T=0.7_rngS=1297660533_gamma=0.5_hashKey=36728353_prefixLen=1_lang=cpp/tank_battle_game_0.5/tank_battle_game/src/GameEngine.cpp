#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and scoring system.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(new Projectile()), score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, firing,
 * projectile movement, collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    tank_->fire();
    
    // Move the projectile
    projectile_->move();
    
    // Check for collision
    bool collision = projectile_->check_collision();
    
    // Update score if collision occurred
    if (collision) {
        score_->update(100);
    }
    
    std::cout << "Current score: " << score_->get_score() << std::endl;
    std::cout << "Game ended." << std::endl;
}