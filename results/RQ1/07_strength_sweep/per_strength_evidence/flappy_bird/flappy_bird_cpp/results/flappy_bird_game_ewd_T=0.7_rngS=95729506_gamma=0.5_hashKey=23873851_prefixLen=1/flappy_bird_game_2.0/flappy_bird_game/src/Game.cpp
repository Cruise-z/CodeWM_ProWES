#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() : bird_(Bird()), pipe_(Pipe(400.0f, 200.0f)), score_(Score()) {}

// Destructor implementation
Game::~Game() = default;

// Run method implementation
void Game::run() {
    std::cout << "Starting Flappy Bird game..." << std::endl;
    
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate that components work together
    bird_.flap();
    pipe_.move();
    score_.update();
    
    std::cout << "Game executed successfully!" << std::endl;
}