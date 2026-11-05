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
    
    // Example game loop logic
    for (int i = 0; i < 5; ++i) {
        // Move the tank
        tank_->move();
        
        // Fire projectile (if possible)
        if (tank_->fire()) {
            // Create projectile at tank's position
            float tank_x = tank_->get_x();
            float tank_y = tank_->get_y();
            projectile_ = new Projectile(tank_x, tank_y, 1.0f, 0.0f);
        }
        
        // Move projectile if it exists
        if (projectile_) {
            projectile_->move();
            
            // Check for collision with a target (example target position)
            if (projectile_->check_collision(100.0f, 50.0f)) {
                // Update score when projectile hits target
                score_->update(100);
                
                // Clean up projectile after hit
                delete projectile_;
                projectile_ = nullptr;
            }
        }
        
        // Display current state
        std::cout << "Tank position: (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
        if (projectile_) {
            std::cout << "Projectile position: (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
        }
        std::cout << "Current score: " << score_->get_score() << std::endl;
        std::cout << "---" << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score_->get_score() << std::endl;
}