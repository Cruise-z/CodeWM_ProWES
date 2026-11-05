#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {
    // Initialize the board with zeros (empty positions)
}

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    // In a real implementation, this might initialize game state,
    // display the initial board, etc.
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    // In a real implementation, this might display final results,
    // clean up resources, etc.
}