#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and score tracking systems.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(new Projectile()), score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles tank movement,
 * projectile firing and movement, and collision detection.
 * The loop continues until the game is explicitly stopped.
 */
void GameEngine::run() {
    std::cout << "Game started!" << std::endl;
    
    // Main game loop
    while (true) {
        // Move the tank
        tank_->move();
        
        // Fire projectile (this could be conditional based on game state)
        Projectile* new_projectile = tank_->fire();
        if (new_projectile != nullptr) {
            // Replace the old projectile with the new one
            delete projectile_;
            projectile_ = new_projectile;
        }
        
        // Move the projectile
        projectile_->move();
        
        // Check for collisions
        if (projectile_->check_collision()) {
            // Update score when collision occurs
            score_->update();
            
            // Reset projectile after collision
            delete projectile_;
            projectile_ = new Projectile();
        }
        
        // For demonstration purposes, break after a few iterations
        // In a real game, this would be replaced with proper game end conditions
        static int iterations = 0;
        iterations++;
        if (iterations > 10) {
            break;
        }
    }
    
    std::cout << "Game ended! Final score: " << score_->get_score() << std::endl;
}