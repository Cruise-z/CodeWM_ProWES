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
    
    // Main game loop simulation
    for (int i = 0; i < 10; ++i) {
        // Bird flap action
        bird.flap();
        
        // Pipe movement
        pipe.move();
        
        // Score update
        score.update();
        
        // Print current state for demonstration
        std::cout << "Bird position: " << bird.getPosition() 
                  << ", Pipe x: " << pipe.getX()
                  << ", Score: " << score.getScore() << std::endl;
    }
    
    std::cout << "Game ended" << std::endl;
}