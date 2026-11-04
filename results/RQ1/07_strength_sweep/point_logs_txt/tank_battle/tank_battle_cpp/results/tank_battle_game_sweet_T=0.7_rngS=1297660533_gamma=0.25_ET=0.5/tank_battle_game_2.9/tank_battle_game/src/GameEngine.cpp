#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
GameEngine::GameEngine() : tank_(nullptr), projectile_(nullptr), score_(nullptr) {
    // Initialize game entities
    tank_ = new Tank(0.0f, 0.0f);
    projectile_ = new Projectile();
    score_ = new Score();
}

// Destructor implementation
GameEngine::~GameEngine() {
    // Clean up dynamically allocated memory
    delete tank_;
    delete projectile_;
    delete score_;
}

// Run method implementation - main game loop
void GameEngine::run() {
    std::cout << "Starting game engine...\n";
    
    // Example game loop logic
    // In a real implementation, this would contain the actual game loop
    // with input handling, updating, rendering, etc.
    
    // For now, demonstrate basic functionality
    if (tank_) {
        tank_->move();
        std::cout << "Tank moved to position (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    }
    
    if (tank_ && projectile_) {
        // Fire a projectile
        Projectile new_projectile = tank_->fire();
        std::cout << "Fired projectile from tank\n";
        
        // Move the projectile
        new_projectile.move();
        std::cout << "Projectile moved to position (" << new_projectile.get_x() << ", " << new_projectile.get_y() << ")\n";
    }
    
    if (score_) {
        // Update score
        score_->update(10);
        std::cout << "Score updated to: " << score_->get_score() << "\n";
    }
    
    std::cout << "Game engine finished.\n";
}