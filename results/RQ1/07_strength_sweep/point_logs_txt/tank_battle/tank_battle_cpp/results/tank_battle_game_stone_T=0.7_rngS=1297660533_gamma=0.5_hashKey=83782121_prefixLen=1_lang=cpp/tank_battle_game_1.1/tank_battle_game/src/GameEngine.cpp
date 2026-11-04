#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new Game Engine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()),
      game_running_(true) {}

/**
 * @brief Destroy the Game Engine object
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
 * until the game ends. It handles tank movement, projectile firing,
 * collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Main game loop
    while (game_running_) {
        // Move tank
        tank_->move(10, 20);
        
        // Fire projectile
        projectile_ = tank_->fire();
        
        if (projectile_ != nullptr) {
            // Move projectile
            projectile_->move();
            
            // Check collision
            bool collided = projectile_->check_collision(100, 100);
            
            if (collided) {
                // Update score when projectile hits target
                score_->update(1);
                std::cout << "Tank destroyed! Current score: " << score_->get_score() << std::endl;
                
                // Reset projectile after collision
                delete projectile_;
                projectile_ = nullptr;
            }
        }
        
        // Break after one iteration for this simple demo
        game_running_ = false;
    }
    
    std::cout << "Game ended. Final score: " << score_->get_score() << std::endl;
}