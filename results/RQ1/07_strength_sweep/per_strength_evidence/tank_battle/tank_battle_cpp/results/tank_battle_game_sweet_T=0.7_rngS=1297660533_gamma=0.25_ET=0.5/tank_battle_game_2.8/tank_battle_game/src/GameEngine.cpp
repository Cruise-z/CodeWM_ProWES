#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine object.
 */
GameEngine::GameEngine() : tank_(new Tank(0.0f, 0.0f)), 
                           projectile_(nullptr), 
                           score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method initializes the game and enters the main loop where it
 * handles game updates, user input, and rendering.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Example game loop logic
    // In a real implementation, this would contain actual game logic
    // such as handling input, updating entities, checking collisions, etc.
    
    // Move tank
    tank_->move(1.0f, 1.0f);
    
    // Fire projectile
    projectile_ = new Projectile(tank_->get_x(), tank_->get_y(), 1.0f, 1.0f);
    
    // Move projectile
    projectile_->move();
    
    // Check collision (simplified for example)
    if (projectile_ != nullptr) {
        // Simple collision check - in a real game this would be more complex
        if (projectile_->get_x() > 10.0f && projectile_->get_y() > 10.0f) {
            score_->update(10);
        }
    }
    
    std::cout << "Game loop finished. Current score: " << score_->get_score() << "\n";
    
    // Clean up
    delete projectile_;
    projectile_ = nullptr;
}