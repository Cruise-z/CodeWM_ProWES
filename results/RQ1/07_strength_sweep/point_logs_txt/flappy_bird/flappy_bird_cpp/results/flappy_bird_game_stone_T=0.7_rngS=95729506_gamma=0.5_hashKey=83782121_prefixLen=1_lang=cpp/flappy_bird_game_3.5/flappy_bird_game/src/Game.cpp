#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() : bird_(new Bird()), pipe_(new Pipe()), score_(new Score()) {}

// Destructor implementation
Game::~Game() {
    delete &bird_;
    delete &pipe_;
    delete &score_;
}

// Run method implementation
void Game::run() {
    // Main game loop
    while (true) {
        // Bird flaps
        bird_.flap();
        
        // Pipe moves
        pipe_.move();
        
        // Score updates
        score_.update();
        
        // Simple exit condition for demonstration
        // In a real game, this would be replaced with proper game state logic
        if (score_.getValue() >= 10) {
            break;
        }
    }
    
    std::cout << "Game ended. Final score: " << score_.getValue() << std::endl;
}