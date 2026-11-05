#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
GameEngine::GameEngine() : tank_(new Tank(0.0f, 0.0f)), 
                           projectile_(nullptr), 
                           score_(new Score()) {}

// Destructor implementation
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

// Run method implementation
void GameEngine::run() {
    std::cout << "Game engine started.\n";
    
    // Main game loop
    while (true) {
        // Handle user input
        handle_user_input();
        
        // Update game state
        update_game_state();
        
        // Process collisions
        process_collisions();
        
        // Break condition for demonstration purposes
        // In a real game, this would be replaced with proper game end conditions
        break;
    }
    
    std::cout << "Game engine stopped.\n";
}

// Update game state implementation
void GameEngine::update_game_state() {
    // Move the tank
    tank_->move();
    
    // If there's a projectile, move it
    if (projectile_) {
        projectile_->move();
    }
}

// Handle user input implementation
void GameEngine::handle_user_input() {
    // For this simple implementation, we'll just simulate some input
    // In a real game, this would read actual user input
    static bool first_call = true;
    if (first_call) {
        std::cout << "Handling user input...\n";
        first_call = false;
    }
}

// Process collisions implementation
void GameEngine::process_collisions() {
    // Check if there's a projectile and if it exists
    if (projectile_) {
        // Create a temporary projectile for collision testing
        Projectile temp_projectile(1.0f, 1.0f, 1.0f, 1.0f);
        
        // Check for collision
        if (projectile_->check_collision(temp_projectile)) {
            // Update score when collision occurs
            score_->update(10);
            
            // Remove the projectile after collision
            delete projectile_;
            projectile_ = nullptr;
        }
    }
}