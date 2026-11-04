#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Constructor initializes the game components
Game::Game() : bird_(Bird()), pipe_(Pipe(300.0, 0.0)), score_(Score()) {}

// Destructor
Game::~Game() = default;

// Run method orchestrates the game loop
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we just ensure the objects are created and functional
    bird_.flap();  // Example usage to demonstrate functionality
    pipe_.move();  // Example usage to demonstrate functionality
    score_.update();  // Example usage to demonstrate functionality
}