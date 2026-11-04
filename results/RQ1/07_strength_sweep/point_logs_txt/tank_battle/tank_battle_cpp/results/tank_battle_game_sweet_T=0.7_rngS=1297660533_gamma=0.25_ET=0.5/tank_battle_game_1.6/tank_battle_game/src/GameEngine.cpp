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
    std::cout << "Game started!" << std::endl;
    
    // Simple game loop - in a real implementation this would be more complex
    // and handle input, rendering, etc.
    for (int i = 0; i < 5; ++i) {
        update();
    }
    
    std::cout << "Game ended!" << std::endl;
}

// Update method implementation - handles game state updates
void GameEngine::update() {
    // Move the tank
    tank_->move();
    
    // Fire a projectile (for demonstration purposes)
    if (projectile_ == nullptr) {
        projectile_ = tank_->fire();
    }
    
    // Move the projectile if it exists
    if (projectile_ != nullptr) {
        projectile_->move();
        
        // Check for collision with another projectile (this is a simplified test case)
        // In a real game, this would involve checking against multiple projectiles or targets
        Projectile test_projectile(10, 10, 1, 1);
        if (projectile_->check_collision(test_projectile)) {
            // Update score when collision occurs
            score_->update(100);
        }
    }
}