#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird_(b), pipe_(p), score_(s) {}

// Run method implementation
void Game::run() {
    // Initialize game state
    bird_.flap();  // Start the bird in a flapping motion
    pipe_.generate();  // Generate initial pipe
    
    // Main game loop
    while (true) {
        // Update bird movement
        bird_.fall();
        
        // Move pipes
        pipe_.move();
        
        // Update score
        score_.update();
        
        // Check for collisions or game over conditions
        // (In a full implementation, this would contain collision detection logic)
        
        // Break condition for testing purposes
        // In a real game, this would be replaced with proper game over detection
        break;
    }
}