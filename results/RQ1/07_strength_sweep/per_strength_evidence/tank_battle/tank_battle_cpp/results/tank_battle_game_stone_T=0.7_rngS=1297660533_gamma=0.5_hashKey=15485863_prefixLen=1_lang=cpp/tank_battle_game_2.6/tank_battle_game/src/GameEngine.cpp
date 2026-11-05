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
GameEngine::GameEngine() : tank_(nullptr), projectile_(nullptr), score_(nullptr) {
    // Initialize the game components
    tank_ = new Tank(100, 100);
    score_ = new Score();
}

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
    projectile_ = tank_->fire(1, 0);
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
        
        // Check for collision
        if (projectile_->check_collision(*tank_)) {
            // Update score when collision occurs
            score_->update(100);
        }
    }
    
    // Print current score for demonstration
    std::cout << "Current score: " << score_->get_score() << std::endl;
}

GameEngine::~GameEngine() {
    // Clean up dynamically allocated memory
    delete tank_;
    delete projectile_;
    delete score_;
}