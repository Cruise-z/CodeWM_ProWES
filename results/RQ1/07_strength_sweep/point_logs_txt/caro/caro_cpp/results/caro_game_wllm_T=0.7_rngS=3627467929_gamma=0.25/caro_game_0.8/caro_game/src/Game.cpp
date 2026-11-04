#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {
    // Initialize the board with zeros (empty cells)
}

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    // Game logic would go here
    // For now, just print a message
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    // Cleanup logic would go here
    // For now, just print a message
}