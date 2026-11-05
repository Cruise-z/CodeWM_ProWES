#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor initializes references to the domain entities
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Run method orchestrates the game loop
void Game::run() {
    // Initialize game state
    bird.flap();  // Initial flap to start the game
    pipe.generate();  // Generate initial pipe
    
    // Game loop - simplified for this implementation
    // In a real implementation, this would contain proper game loop logic
    // with timing, input handling, and rendering
    bird.fall();  // Apply gravity
    pipe.move();  // Move pipe towards the bird
    score.update();  // Update score (simplified)
}