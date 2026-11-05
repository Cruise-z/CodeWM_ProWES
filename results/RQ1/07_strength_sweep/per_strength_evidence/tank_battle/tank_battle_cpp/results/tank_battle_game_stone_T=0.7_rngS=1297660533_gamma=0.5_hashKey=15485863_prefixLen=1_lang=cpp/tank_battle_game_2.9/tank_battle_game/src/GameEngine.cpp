#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance
 * 
 * Initializes all game components including the tank, projectile,
 * and score system.
 */
GameEngine::GameEngine() : tank_(new Tank(100, 100)), 
                           projectile_(new Projectile(0, 0, 0, 0)), 
                           score_(new Score()) {}

/**
 * @brief Runs the main game loop
 * 
 * Executes the primary game logic including tank movement,
 * projectile firing and movement, collision detection, and
 * score updates.
 */
void GameEngine::run() {
    // Initialize the game state
    std::cout << "Starting Tank Game..." << std::endl;
    
    // Move the tank
    tank_->move(10, 10);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
    
    // Fire a projectile
    if (tank_->fire(1, 0)) {
        std::cout << "Projectile fired!" << std::endl;
        
        // Move the projectile
        projectile_->move();
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
        
        // Check for collision
        if (projectile_->check_collision(*tank_)) {
            std::cout << "Collision detected!" << std::endl;
            score_->update(100);
            std::cout << "Score updated to: " << score_->get_score() << std::endl;
        }
    }
    
    std::cout << "Game ended." << std::endl;
}