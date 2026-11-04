#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {
    // Initialize the board with zeros (empty positions)
}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    // In a real implementation, this might initialize game state,
    // reset the board, or start the game loop
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    // In a real implementation, this might clean up resources,
    // display final results, or handle game over conditions
}