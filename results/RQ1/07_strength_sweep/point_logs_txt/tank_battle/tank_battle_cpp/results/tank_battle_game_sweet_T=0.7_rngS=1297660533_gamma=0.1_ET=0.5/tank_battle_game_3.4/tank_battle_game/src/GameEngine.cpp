#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(new Score()) {
}

/**
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method initializes the game state and runs the main game loop
 * until the game ends. It handles updating game entities and managing
 * game flow.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Initialize game state
    bool game_running = true;
    
    // Main game loop
    while (game_running) {
        // Update tank movement
        tank_->move();
        
        // Check if tank should fire
        // In a real implementation, this might be based on input or AI logic
        if (true) { // Simplified condition for demonstration
            // Fire projectile
            projectile_ = tank_->fire();
            
            // Move projectile
            if (projectile_ != nullptr) {
                projectile_->move();
                
                // Check collision
                // For simplicity, assume we're checking against a static target
                // In a full implementation, this would check against multiple targets
                
                // Update score (simplified - in reality this would depend on hit detection)
                score_->update(10);
            }
        }
        
        // Simple game exit condition for demo purposes
        static int frame_count = 0;
        frame_count++;
        if (frame_count > 100) {
            game_running = false;
        }
    }
    
    std::cout << "Game ended. Final score: " << score_->get_score() << "\n";
}