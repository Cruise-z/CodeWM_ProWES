#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Game execution loop
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the interaction between components
    
    // Simulate a simple game flow
    bird.flap();
    pipe.move();
    score.update();
    
    // Additional game logic could go here
    // such as collision detection, game state management, etc.
}