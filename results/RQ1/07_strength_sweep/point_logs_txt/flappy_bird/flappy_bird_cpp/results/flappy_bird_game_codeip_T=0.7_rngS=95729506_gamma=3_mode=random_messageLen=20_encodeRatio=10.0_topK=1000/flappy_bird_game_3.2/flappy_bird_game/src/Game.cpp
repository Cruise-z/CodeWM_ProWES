#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Implementation of Game class
Game::Game() : bird_(new Bird()), pipe_(new Pipe()), score_(new Score()) {}

Game::~Game() {
    delete &bird_;
    delete &pipe_;
    delete &score_;
}

void Game::run() {
    // Main game loop
    while (true) {
        // Handle bird flap
        bird_.flap();
        
        // Move pipes
        pipe_.move();
        
        // Update score
        score_.update();
        
        // Check for collisions or game over conditions
        // This is a simplified version - in a real implementation,
        // you would have more complex collision detection and game state management
        
        // Break condition for demo purposes - in a real game this would be more complex
        break;
    }
}