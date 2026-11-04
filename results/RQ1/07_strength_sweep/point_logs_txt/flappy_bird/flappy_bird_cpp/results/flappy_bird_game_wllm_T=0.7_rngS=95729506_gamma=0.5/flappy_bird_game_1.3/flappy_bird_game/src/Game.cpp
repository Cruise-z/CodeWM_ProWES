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
    // Initialize game state
    std::cout << "Game started" << std::endl;
    
    // Main game loop
    for (int i = 0; i < 10; ++i) {  // Simulate some game iterations
        bird.flap();   // Bird flaps
        pipe.move();   // Pipe moves
        score.update(); // Score updates
        
        // Print current state for debugging
        std::cout << "Bird position: " << bird.getPosition() 
                  << ", Pipe x: " << pipe.getX() 
                  << ", Score: " << score.getScore() << std::endl;
    }
    
    std::cout << "Game ended" << std::endl;
}