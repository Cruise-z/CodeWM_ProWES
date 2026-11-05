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
    bool gameRunning = true;
    
    // Main game loop
    while (gameRunning) {
        // Handle input (flap)
        bird_.flap();
        
        // Update game objects
        pipe_.move();
        bird_.fall();
        score_.update();
        
        // Check for collisions or game over conditions
        if (checkCollision()) {
            gameRunning = false;
        }
        
        // Render game state (in a real implementation this would involve graphics)
        render();
    }
}

// Helper method to check collision between bird and pipes
bool Game::checkCollision() {
    // Simple collision detection logic
    // In a full implementation, this would check bird position against pipe positions
    return false; // Placeholder for actual collision logic
}

// Helper method to render game state
void Game::render() {
    // In a real implementation, this would draw the game state to screen
    std::cout << "Rendering game state..." << std::endl;
}