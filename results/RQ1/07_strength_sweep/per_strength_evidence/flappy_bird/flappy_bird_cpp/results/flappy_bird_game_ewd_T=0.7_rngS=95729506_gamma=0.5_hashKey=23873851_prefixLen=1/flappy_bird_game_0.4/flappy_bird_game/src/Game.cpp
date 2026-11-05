#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

Game::Game() : bird_(new Bird()), pipe_(new Pipe(400.0f, 300.0f)), score_(new Score()) {}

Game::~Game() {
    delete bird_;
    delete pipe_;
    delete score_;
}

void Game::run() {
    // Game loop - simplified for this implementation
    // In a real implementation, this would contain the main game loop
    // with input handling, update logic, and rendering
    
    // For now, we'll just demonstrate the basic orchestration
    bird_->flap();
    pipe_->move();
    score_->update();
}