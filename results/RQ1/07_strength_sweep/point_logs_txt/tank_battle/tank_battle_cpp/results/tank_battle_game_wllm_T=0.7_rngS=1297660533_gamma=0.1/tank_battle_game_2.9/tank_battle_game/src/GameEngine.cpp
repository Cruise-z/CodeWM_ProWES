#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
GameEngine::GameEngine() : tank_(nullptr), projectile_(nullptr), score_(nullptr) {
    // Initialize game components
    tank_ = new Tank(0.0f, 0.0f);
    score_ = new Score();
}

// Destructor implementation
GameEngine::~GameEngine() {
    // Clean up dynamically allocated memory
    delete tank_;
    delete projectile_;
    delete score_;
}

// Run method implementation
void GameEngine::run() {
    // Main game loop
    std::cout << "Starting game loop..." << std::endl;
    
    // Example of game logic execution
    if (tank_) {
        tank_->move();
        projectile_ = tank_->fire();
    }
    
    if (projectile_) {
        projectile_->move();
        // Simple collision check (for demonstration)
        // In a real game, this would involve more complex collision detection
        if (projectile_->get_x() > 10.0f || projectile_->get_y() > 10.0f) {
            if (score_) {
                score_->update();
            }
        }
    }
    
    std::cout << "Game loop completed." << std::endl;
}