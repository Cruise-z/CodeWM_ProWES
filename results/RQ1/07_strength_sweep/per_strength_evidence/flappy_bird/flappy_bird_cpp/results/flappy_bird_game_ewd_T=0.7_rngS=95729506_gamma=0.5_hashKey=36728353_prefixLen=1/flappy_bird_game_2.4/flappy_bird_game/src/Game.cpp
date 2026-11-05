#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

Game::Game()
    : bird_(Bird()),
      pipe_(Pipe()),
      score_(Score()) {}

Game::~Game() = default;

void Game::run() {
    // Main game loop
    while (true) {
        // Handle bird flapping
        bird_.flap();
        
        // Move pipes
        pipe_.move();
        
        // Update score
        score_.update();
        
        // Break condition for demo purposes
        // In a real game, this would be replaced with proper game logic
        break;
    }
}