#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new Game Engine object
 */
GameEngine::GameEngine() : tank_(new Tank(0, 0)), projectile_(nullptr), score_(new Score()) {}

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
 * This method starts the game execution and manages the game lifecycle,
 * including updating game state, handling user input, and rendering updates.
 */
void GameEngine::run() {
    std::cout << "Starting tank game..." << std::endl;
    
    // Example game loop logic
    // In a real implementation, this would contain actual game logic
    // such as input handling, state updates, and rendering
    
    // For now, we'll just demonstrate the basic workflow
    tank_->move(10, 10);
    projectile_ = tank_->fire();
    
    if (projectile_) {
        projectile_->move();
        // Simulate collision detection
        bool collision = projectile_->check_collision(10, 10);
        if (collision) {
            score_->update();
        }
    }
    
    std::cout << "Game ended. Final score: " << score_->get_score() << std::endl;
}