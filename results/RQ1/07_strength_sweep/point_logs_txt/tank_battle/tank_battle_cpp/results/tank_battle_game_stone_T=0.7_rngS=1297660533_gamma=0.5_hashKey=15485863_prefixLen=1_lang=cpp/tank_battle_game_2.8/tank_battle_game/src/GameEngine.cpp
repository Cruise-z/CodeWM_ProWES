#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance
 * 
 * Initializes all game components including the tank, projectile, and score.
 */
GameEngine::GameEngine() : tank_(new Tank(100, 100)), 
                           projectile_(new Projectile(0, 0, 0, 0)), 
                           score_(new Score()) {}

/**
 * @brief Runs the main game loop
 * 
 * Executes the core game logic including tank movement, projectile firing,
 * projectile movement, and collision detection.
 */
void GameEngine::run() {
    // Move the tank
    tank_->move(10, 0);
    
    // Fire a projectile
    // In a real implementation, this would involve creating a new projectile
    // at the tank's position with appropriate velocity
    // For simplicity, we'll just reset the projectile to the tank's position
    // and set a simple velocity
    projectile_->~Projectile(); // Destroy old projectile
    new(projectile_) Projectile(tank_->get_x(), tank_->get_y(), 5, 0);
    
    // Move the projectile
    projectile_->move();
    
    // Check for collision with the tank
    if (projectile_->check_collision(*tank_)) {
        // Update score when collision occurs
        score_->update(100);
        std::cout << "Collision detected! Score: " << score_->get_score() << std::endl;
    }
}