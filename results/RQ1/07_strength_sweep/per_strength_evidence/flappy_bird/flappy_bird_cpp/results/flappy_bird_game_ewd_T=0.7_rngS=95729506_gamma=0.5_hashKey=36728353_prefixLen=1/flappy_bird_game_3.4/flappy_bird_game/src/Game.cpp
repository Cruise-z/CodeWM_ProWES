#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

Game::Game()
    : bird_(Bird{}), pipe_(Pipe{}), score_(Score{}) {}

Game::~Game() = default;

void Game::run() {
    // Main game loop
    while (true) {
        // Update bird movement
        bird_.fall();
        
        // Move pipes
        pipe_.move();
        
        // Update score
        score_.update();
        
        // Break condition - in a real game this would be more complex
        // For this minimal implementation, we'll break after one iteration
        break;
    }
}