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
    bird.flap();  // Start with a flap to give the bird some initial movement
    pipe.move();  // Move the pipe once at the start
    
    // Simple game loop - in a real implementation this would be more complex
    // with proper timing, collision detection, etc.
    std::cout << "Game started!" << std::endl;
    
    // Update score (this is a simplified version)
    score.update();
    
    // In a real game, this would continue until game over condition
    // For now, just print some status
    std::cout << "Bird height: " << bird.getHeight() << std::endl;
    std::cout << "Pipe position: " << pipe.getX() << std::endl;
    std::cout << "Score: " << score.getScore() << std::endl;
    
    std::cout << "Game ended." << std::endl;
}