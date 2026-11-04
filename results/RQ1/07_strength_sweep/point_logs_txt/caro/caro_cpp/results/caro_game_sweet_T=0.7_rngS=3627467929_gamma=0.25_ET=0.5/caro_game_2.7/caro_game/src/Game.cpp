#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {
    // Initialize empty board with 9 positions (0-8)
    // 0 represents empty cell
    // 1 represents player1 mark
    // 2 represents player2 mark
}

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // Game initialization logic would go here
    // For now, just print a message
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
    // Game cleanup logic would go here
    // For now, just print a message
}