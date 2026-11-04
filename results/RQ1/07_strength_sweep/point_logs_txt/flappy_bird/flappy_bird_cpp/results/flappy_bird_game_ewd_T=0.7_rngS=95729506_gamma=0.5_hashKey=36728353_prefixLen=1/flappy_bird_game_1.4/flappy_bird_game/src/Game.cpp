#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor implementation
Game::Game(Bird& b, Pipe& p, Score& s) 
    : bird(b), pipe(p), score(s) {}

// Run method implementation
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the orchestration of components
    
    // Example of how components might be used in a game loop:
    // while (gameRunning) {
    //     bird.flap();  // Handle input
    //     bird.fall();  // Apply physics
    //     pipe.move();  // Move pipes
    //     pipe.generate();  // Generate new pipes
    //     score.update();  // Update score
    // }
    
    // Since this is a minimal implementation for the protocol test,
    // we'll just ensure all components are called without errors
    bird.flap();
    bird.fall();
    pipe.move();
    pipe.generate();
    score.update();
}