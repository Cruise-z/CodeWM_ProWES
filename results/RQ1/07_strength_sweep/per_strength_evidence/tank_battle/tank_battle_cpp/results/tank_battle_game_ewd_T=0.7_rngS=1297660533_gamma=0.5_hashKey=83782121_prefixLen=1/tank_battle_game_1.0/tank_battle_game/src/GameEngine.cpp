#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object.
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {
}

/**
 * @brief Destroy the GameEngine object.
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop.
 * 
 * This method initializes the game state and executes the main game loop,
 * handling updates to tank positions, projectile movements, and collision detection.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Initialize game state
    tank_->move(0, 0);
    
    // Main game loop
    for (int i = 0; i < 5; ++i) {
        // Move tank
        tank_->move(i, i);
        
        // Fire projectile
        if (projectile_ != nullptr) {
            delete projectile_;
        }
        projectile_ = tank_->fire();
        
        // Move projectile
        if (projectile_ != nullptr) {
            projectile_->move();
            
            // Check collision
            auto pos = projectile_->get_position();
            if (projectile_->check_collision(pos.x, pos.y)) {
                // Update score when collision occurs
                score_->update();
            }
        }
        
        std::cout << "Round " << (i+1) << " completed. Score: " << score_->get_score() << "\n";
    }
    
    std::cout << "Game over! Final score: " << score_->get_score() << "\n";
}