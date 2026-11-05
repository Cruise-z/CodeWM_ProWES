#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"
#include <iostream>

// Constructor initializes all game components
Game::Game() : bird_(new Bird()), pipe_(new Pipe()), score_(new Score()) {}

// Destructor cleans up dynamically allocated memory
Game::~Game() {
    delete &bird_;
    delete &pipe_;
    delete &score_;
}

// Main game loop
void Game::run() {
    // Initialize game state
    bool game_over = false;
    
    // Main game loop
    while (!game_over) {
        // Update bird position (gravity)
        bird_.fall();
        
        // Move pipes
        pipe_.move();
        
        // Update score
        score_.update();
        
        // Check for collisions or game over conditions
        // For simplicity, this is a placeholder - in a full implementation
        // you would check collision between bird and pipes
        if (bird_.getPosition() < 0 || bird_.getPosition() > 1000) { // Example boundary check
            game_over = true;
        }
        
        // Generate new pipes occasionally
        if (pipe_.getXPosition() < -50) { // When pipe moves off screen
            pipe_.generate();
        }
        
        // Simple delay to control game speed (in a real game, you'd use proper timing)
        // This is just to demonstrate the flow
        std::cout << "Bird position: " << bird_.getPosition() 
                  << ", Pipe X: " << pipe_.getXPosition()
                  << ", Score: " << score_.getValue() << std::endl;
    }
    
    std::cout << "Game Over! Final Score: " << score_.getValue() << std::endl;
}