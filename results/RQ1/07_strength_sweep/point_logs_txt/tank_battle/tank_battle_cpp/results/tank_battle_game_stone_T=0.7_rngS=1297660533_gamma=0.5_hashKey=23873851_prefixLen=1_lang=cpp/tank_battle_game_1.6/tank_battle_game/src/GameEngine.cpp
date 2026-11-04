#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
GameEngine::GameEngine() 
    : tank_(new Tank(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(new Score()),
      game_running_(true) {
}

// Destructor implementation
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

// Main game loop implementation
void GameEngine::run() {
    std::cout << "Starting tank game...\n";
    
    // Game loop
    while (game_running_) {
        // Move the tank
        tank_->move(10.0f, 10.0f);
        
        // Fire a projectile
        projectile_ = tank_->fire(20.0f, 20.0f);
        
        // Move the projectile
        if (projectile_ != nullptr) {
            projectile_->move();
            
            // Check for collision with a target tank
            Tank target_tank(20.0f, 20.0f);
            if (projectile_->check_collision(target_tank)) {
                // Update score when collision occurs
                score_->update();
                
                // Clean up projectile after collision
                delete projectile_;
                projectile_ = nullptr;
            }
        }
        
        // End the game after one iteration for this simple demo
        game_running_ = false;
    }
    
    std::cout << "Game finished. Final score: " << score_->get_score() << "\n";
}