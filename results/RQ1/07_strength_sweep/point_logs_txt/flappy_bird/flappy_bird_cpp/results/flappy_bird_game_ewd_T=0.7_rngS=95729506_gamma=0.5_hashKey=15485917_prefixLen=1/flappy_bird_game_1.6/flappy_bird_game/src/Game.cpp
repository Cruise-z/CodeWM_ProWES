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
    bird.flap();  // Start the bird in a flapping state
    
    // Main game loop simulation
    for (int i = 0; i < 10; ++i) {  // Simulate 10 game steps
        bird.fall();  // Apply gravity
        pipe.move();  // Move pipes
        score.update();  // Update score
        
        // Check if pipe is off screen
        if (pipe.isOffScreen()) {
            pipe.reset(800.0f);  // Reset pipe to right side
        }
        
        // Simple collision detection (simplified for this example)
        // In a real implementation, this would check more thoroughly
        if (i == 5) {  // Simulate collision at step 5
            std::cout << "Collision detected!" << std::endl;
            break;
        }
    }
    
    std::cout << "Game ended with score: " << score.getScore() << std::endl;
}