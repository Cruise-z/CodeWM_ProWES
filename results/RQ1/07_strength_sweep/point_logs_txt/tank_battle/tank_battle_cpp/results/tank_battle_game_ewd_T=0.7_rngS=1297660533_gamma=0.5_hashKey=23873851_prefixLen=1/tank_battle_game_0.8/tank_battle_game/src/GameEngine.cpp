#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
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
 * This method initializes the game state and executes the main game loop
 * which handles updating game objects, processing input, and rendering
 * the current game state.
 */
void GameEngine::run() {
    std::cout << "Starting tank game..." << std::endl;
    
    // Main game loop
    for (int i = 0; i < 5; ++i) {  // Simulate 5 game steps for demo
        std::cout << "Game step " << (i+1) << std::endl;
        
        // Move the tank
        tank_->move();
        
        // Fire projectile (every 2nd step for demo)
        if (i % 2 == 1) {
            projectile_ = tank_->fire();
            if (projectile_) {
                projectile_->move();
                projectile_->check_collision();
                
                // Update score when projectile hits something
                score_->update();
            }
        }
        
        // Display current score
        std::cout << "Current score: " << score_->get_score() 
                  << " (Tanks destroyed: " << score_->get_tanks_destroyed() << ")" << std::endl;
    }
    
    std::cout << "Game ended." << std::endl;
}