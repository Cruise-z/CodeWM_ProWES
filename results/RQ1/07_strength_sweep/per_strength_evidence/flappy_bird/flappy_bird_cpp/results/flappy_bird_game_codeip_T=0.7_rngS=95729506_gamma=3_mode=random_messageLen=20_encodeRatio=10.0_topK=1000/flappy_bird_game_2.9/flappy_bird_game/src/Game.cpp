#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

void Game::run() {
    // Initialize game components
    bird.flap();  // Start the bird in motion
    pipe.generate();  // Generate initial pipe
    
    // Main game loop simulation
    for (int i = 0; i < 10; ++i) {
        bird.fall();  // Bird falls due to gravity
        pipe.move();  // Pipe moves towards the bird
        score.update();  // Update score based on game progress
    }
}