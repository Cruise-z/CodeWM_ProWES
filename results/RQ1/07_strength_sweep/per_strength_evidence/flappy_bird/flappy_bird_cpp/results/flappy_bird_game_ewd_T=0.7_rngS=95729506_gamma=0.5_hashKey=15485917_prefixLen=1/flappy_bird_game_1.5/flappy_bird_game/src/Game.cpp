#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Run method implementation
void Game::run() {
    // Initialize game components
    bird.flap();  // Start with an initial flap
    
    // Simple game loop simulation
    for (int i = 0; i < 10; ++i) {
        // Update bird movement
        bird.fall();
        
        // Move pipes
        pipe.move();
        
        // Update score
        score.update();
        
        // Check if pipe is off screen
        if (pipe.isOffScreen()) {
            // Reset pipe position
            pipe.reset(800.0f);  // Reset to right edge of screen
        }
        
        // Display current state (for demonstration purposes)
        std::cout << "Bird Position: " << bird.getPosition() 
                  << ", Pipe X: " << pipe.getX() 
                  << ", Score: " << score.getScore() << std::endl;
    }
}