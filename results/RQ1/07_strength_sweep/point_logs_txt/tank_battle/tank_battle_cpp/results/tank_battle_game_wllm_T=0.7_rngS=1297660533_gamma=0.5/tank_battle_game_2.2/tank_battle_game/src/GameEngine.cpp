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

// Run method implementation
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // For now, just run a simple update cycle
    // In a full implementation, this would contain the main game loop
    update();
    
    std::cout << "Game loop finished." << std::endl;
}

// Update method implementation
void GameEngine::update() {
    // Move the tank
    tank_->move(10, 20);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile if it exists
    if (projectile_ != nullptr) {
        projectile_->move();
    }
    
    // Check collision (this would be more complex in a real game)
    if (projectile_ != nullptr) {
        bool collided = projectile_->check_collision(15, 25);
        if (collided) {
            score_->update(100);
        }
    }
    
    // Render the game state
    render();
}

// Render method implementation
void GameEngine::render() {
    std::cout << "Rendering game state..." << std::endl;
    
    // Get tank position
    auto tank_pos = tank_->get_position();
    std::cout << "Tank at position (" << tank_pos.first << ", " << tank_pos.second << ")" << std::endl;
    
    // Get projectile position if it exists
    if (projectile_ != nullptr) {
        auto proj_pos = projectile_->get_position();
        std::cout << "Projectile at position (" << proj_pos.first << ", " << proj_pos.second << ")" << std::endl;
    }
    
    // Display current score
    std::cout << "Current score: " << score_->get_score() << std::endl;
}