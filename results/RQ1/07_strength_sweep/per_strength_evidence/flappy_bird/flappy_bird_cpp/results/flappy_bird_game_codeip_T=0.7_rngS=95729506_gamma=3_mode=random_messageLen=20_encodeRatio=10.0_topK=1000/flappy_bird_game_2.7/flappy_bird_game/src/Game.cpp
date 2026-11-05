#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"
#include <iostream>

Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

void Game::run() {
    // Initialize game components
    bird.flap();  // Start with a flap to give initial upward momentum
    pipe.generate();  // Generate initial pipe
    
    // Simple game loop simulation
    for (int i = 0; i < 10; ++i) {
        bird.fall();  // Apply gravity
        pipe.move();  // Move pipes
        score.update();  // Update score (dummy update for now)
        
        // Print current state for debugging
        std::cout << "Bird Y: " << bird.get_y_position() 
                  << ", Pipe X: " << pipe.get_x_position()
                  << ", Score: " << score.get_score() << std::endl;
    }
}