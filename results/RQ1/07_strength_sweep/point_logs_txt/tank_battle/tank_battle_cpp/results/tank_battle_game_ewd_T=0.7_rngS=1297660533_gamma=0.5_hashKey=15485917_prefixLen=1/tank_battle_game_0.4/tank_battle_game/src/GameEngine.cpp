#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 * 
 * Initializes all game components including the tank, projectile, and score.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Destroy the GameEngine object
 * 
 * Cleans up any resources held by the game components.
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * Executes the game loop which handles tank movement, firing,
 * projectile movement, collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // In a real implementation, this would contain the main game loop
    // with proper timing, input handling, rendering, etc.
    // For this exercise, we'll just demonstrate the interaction
    
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    if (tank_->fire()) {
        // Create projectile at tank's position
        float tank_x = tank_->get_x();
        float tank_y = tank_->get_y();
        projectile_ = new Projectile(tank_x, tank_y, 1.0f, 0.0f); // Moving right
    }
    
    // Move the projectile if it exists
    if (projectile_ != nullptr && projectile_->is_active()) {
        projectile_->move();
        
        // Check for collision with a target (simplified)
        // In a real game, we'd have multiple tanks to check against
        float target_x = 500.0f; // Example target position
        float target_y = 500.0f;
        
        if (projectile_->check_collision(target_x, target_y)) {
            // Update score when projectile hits target
            score_->update(100);
            std::cout << "Hit detected! Score: " << score_->get_score() << std::endl;
            
            // Deactivate projectile after hit
            delete projectile_;
            projectile_ = nullptr;
        }
    }
    
    std::cout << "Game loop completed." << std::endl;
}