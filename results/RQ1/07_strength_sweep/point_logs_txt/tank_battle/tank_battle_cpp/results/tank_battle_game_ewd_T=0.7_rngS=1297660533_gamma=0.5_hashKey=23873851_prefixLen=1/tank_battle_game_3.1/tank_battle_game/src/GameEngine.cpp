/*
 * GameEngine.cpp
 * 
 * This file implements the GameEngine class which orchestrates the main game loop
 * and manages the interaction between game entities like Tank, Projectile, and Score.
 */

#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * Constructor for GameEngine
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(new Projectile()), score_(new Score()) {}

/**
 * Destructor for GameEngine
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * Run the main game loop
 * 
 * This method initializes the game state and runs the main loop until the game ends.
 */
void GameEngine::run() {
    // Initialize game state
    // In a more complex implementation, this might include loading assets, initializing scores, etc.
    
    // Main game loop
    while (true) {
        // Update tank movement
        tank_->move();
        
        // Handle tank firing
        tank_->fire();
        
        // Update projectile movement
        projectile_->move();
        
        // Check for collisions
        if (projectile_->check_collision()) {
            // Update score when a collision occurs
            score_->update(100); // Assuming 100 points per hit
        }
        
        // In a real implementation, this would contain game logic
        // such as checking for win/lose conditions, updating display, etc.
        // For now, we'll just break after one iteration to avoid infinite loop in this simple test
        break;
    }
}