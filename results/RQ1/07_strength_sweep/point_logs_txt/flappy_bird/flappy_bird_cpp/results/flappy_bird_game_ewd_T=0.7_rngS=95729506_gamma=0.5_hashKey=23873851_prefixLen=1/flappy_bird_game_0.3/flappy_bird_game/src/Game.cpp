#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"
#include <iostream>

Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

void Game::run() {
    // Initialize game objects
    bird.flap();  // Initial flap to start the game
    pipe.move();  // Move pipe to start the game
    
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        bird.fall();  // Apply gravity
        pipe.move();  // Move pipes
        
        // Check if pipe is off screen
        if (pipe.isOffScreen()) {
            pipe.reset(800.0f);  // Reset pipe to right side
        }
        
        // Update score
        score.update();
        
        // Print current state for debugging
        std::cout << "Bird Position: " << bird.getPosition() 
                  << ", Pipe X: " << pipe.getX()
                  << ", Score: " << score.getScore() << std::endl;
    }
}