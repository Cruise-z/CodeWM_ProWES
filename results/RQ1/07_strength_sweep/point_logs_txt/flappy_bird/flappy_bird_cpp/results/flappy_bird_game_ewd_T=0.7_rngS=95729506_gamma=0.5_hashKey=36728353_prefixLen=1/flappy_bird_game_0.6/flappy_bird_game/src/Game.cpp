#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"
#include <iostream>

Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

void Game::run() {
    // Initialize game components
    bird.fall();  // Start falling
    pipe.generate(800.0f, 600.0f);  // Generate initial pipe
    
    // Game loop
    for (int i = 0; i < 10; ++i) {  // Simulate a few frames for testing
        bird.flap();  // Bird flaps
        bird.fall();  // Bird falls due to gravity
        pipe.move();  // Pipe moves left
        score.update();  // Update score
    }
}