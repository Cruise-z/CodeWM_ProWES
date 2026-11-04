#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {}

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // Initialize game state
    board.assign(9, 0);
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
    // Cleanup game state if needed
}