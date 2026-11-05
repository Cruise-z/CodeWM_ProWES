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
GameEngine::GameEngine() : tank_(new Tank(100, 100)), 
                           projectile_(new Projectile(0, 0, 0, 0)), 
                           score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, projectile
 * firing and movement, collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move tank
    tank_->move(10, 10);
    
    // Fire projectile
    // In a real implementation, this would create a new projectile
    // For now, we'll just set up a projectile at the tank's position
    projectile_ = new Projectile(tank_->get_x(), tank_->get_y(), 5, 5);
    
    // Move projectile
    projectile_->move();
    
    // Check collision
    if (projectile_->check_collision(*tank_)) {
        score_->update(100);
        std::cout << "Hit detected! Score: " << score_->get_score() << "\n";
    }
    
    // Cleanup
    delete projectile_;
    projectile_ = nullptr;
    
    std::cout << "Game loop finished.\n";
}