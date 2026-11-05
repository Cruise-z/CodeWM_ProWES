#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

// Destructor implementation
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

// Run method implementation - main game loop
void GameEngine::run() {
    std::cout << "Starting game...\n";
    
    // Initialize game state
    update_tank();
    
    // Main game loop
    for (int i = 0; i < 5; ++i) {  // Simulate 5 game steps for demo
        update_tank();
        update_projectile();
        check_collisions();
        
        std::cout << "Game step " << (i+1) << " completed.\n";
    }
    
    std::cout << "Game ended. Final score: " << score_->get_score() << "\n";
}

// Private helper method to update tank state
void GameEngine::update_tank() {
    // Move tank to a new position
    tank_->move(10 + (rand() % 10), 10 + (rand() % 10));
    
    // Occasionally fire a projectile
    if (rand() % 3 == 0) {  // 1 in 3 chance to fire
        // Delete previous projectile if exists
        if (projectile_ != nullptr) {
            delete projectile_;
        }
        projectile_ = tank_->fire();
    }
}

// Private helper method to update projectile state
void GameEngine::update_projectile() {
    if (projectile_ != nullptr) {
        projectile_->move();
    }
}

// Private helper method to check collisions
void GameEngine::check_collisions() {
    if (projectile_ != nullptr) {
        // Simple collision check with a fixed target at (15, 15)
        if (projectile_->check_collision(15, 15)) {
            score_->destroy_tank();
            delete projectile_;
            projectile_ = nullptr;
        }
    }
}