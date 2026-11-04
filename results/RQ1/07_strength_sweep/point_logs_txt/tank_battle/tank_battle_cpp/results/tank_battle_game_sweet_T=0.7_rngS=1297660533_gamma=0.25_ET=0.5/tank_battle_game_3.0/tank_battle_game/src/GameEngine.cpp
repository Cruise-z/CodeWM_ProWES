#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
GameEngine::GameEngine() : tank_(new Tank()), projectile_(new Projectile()), score_(new Score()) {}

// Destructor implementation
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

// Run method implementation - main game loop
void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Example game loop logic
    // In a real implementation, this would contain the actual game loop
    // with input handling, updating, rendering, etc.
    
    // For now, we'll just demonstrate the basic functionality
    // Move the tank
    tank_->move(1.0f, 1.0f);
    
    // Fire a projectile
    Projectile proj = tank_->fire();
    
    // Move the projectile
    proj.move();
    
    // Update score
    score_->update(10);
    
    std::cout << "Game running. Current score: " << score_->get_score() << std::endl;
}