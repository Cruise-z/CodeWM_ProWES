#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine object
 * 
 * Initializes all game components including the tank, projectile,
 * and scoring system.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Runs the main game loop
 * 
 * Executes the primary game loop which handles tank movement,
 * projectile firing and movement, and collision detection.
 * The loop continues until the game is explicitly stopped.
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Main game loop
    while (true) {
        // Move the tank
        tank_->move();
        
        // Fire projectile (for demonstration purposes, fire every few iterations)
        static int fire_counter = 0;
        if (++fire_counter > 5) {
            projectile_ = tank_->fire().release(); // Release ownership to raw pointer
            fire_counter = 0;
        }
        
        // Move projectile if exists
        if (projectile_ != nullptr) {
            projectile_->move();
            
            // Check for collision
            if (projectile_->check_collision()) {
                // Update score when projectile collides
                score_->update();
                
                // Clean up projectile
                delete projectile_;
                projectile_ = nullptr;
            }
        }
        
        // For demo purposes, break after a few iterations
        static int iteration = 0;
        if (++iteration > 20) {
            break;
        }
    }
    
    std::cout << "Game ended." << std::endl;
    std::cout << "Final score: " << score_->get_score() << std::endl;
    std::cout << "Tanks destroyed: " << score_->get_destroyed_tanks() << std::endl;
}

GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}