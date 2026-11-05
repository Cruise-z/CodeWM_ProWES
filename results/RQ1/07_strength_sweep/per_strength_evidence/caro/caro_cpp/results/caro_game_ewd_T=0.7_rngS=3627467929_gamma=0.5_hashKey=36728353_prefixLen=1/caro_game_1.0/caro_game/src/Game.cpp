#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {
    // Initialize empty board with 9 positions (0-8)
}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    // In a full implementation, this might initialize the game state
    // and begin the game loop
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    // In a full implementation, this might clean up resources
    // and display final results
}