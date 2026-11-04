#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Game execution loop
void Game::run() {
    // Initialize game components
    bird.flap();  // Start with a flap to begin movement
    pipe.generate();  // Generate initial pipes
    
    // Main game loop
    while (true) {
        // Update bird movement
        bird.fall();
        
        // Move pipes
        pipe.move();
        
        // Update score
        score.update();
        
        // Break condition for demo purposes
        // In a real implementation, this would check for collisions or game end conditions
        break;
    }
}