#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game() 
    : bird(Bird()), 
      pipe(Pipe(300.0f, 200.0f)),  // Initialize pipe at some starting position
      score(Score()) {
}

// Destructor implementation
Game::~Game() = default;

// Run method implementation
void Game::run() {
    // Basic game loop - in a real implementation this would be more complex
    // For now just demonstrate the orchestration between components
    
    // Example usage of the components
    bird.flap();
    pipe.move();
    score.update();
}