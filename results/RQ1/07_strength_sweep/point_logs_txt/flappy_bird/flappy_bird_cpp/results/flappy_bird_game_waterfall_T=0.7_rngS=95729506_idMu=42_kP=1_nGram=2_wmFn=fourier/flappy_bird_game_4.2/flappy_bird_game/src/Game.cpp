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
    bird.flap();  // Initial flap to start the bird's movement
    pipe.generate();  // Generate initial pipe
    
    // Game loop - simplified for this exercise
    // In a real implementation, this would contain proper game loop logic
    // with timing, input handling, and rendering calls
    bird.fall();
    pipe.move();
    score.update();
}