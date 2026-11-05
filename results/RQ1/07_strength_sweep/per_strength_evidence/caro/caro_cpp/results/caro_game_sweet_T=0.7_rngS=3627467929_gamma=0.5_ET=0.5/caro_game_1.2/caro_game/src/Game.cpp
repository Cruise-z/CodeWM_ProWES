#include "Game.h"
#include <iostream>

Game::Game() : board(3, std::vector<int>(3, 0)) {}

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game...\n";
    // Initialize the game state
    for (auto& row : board) {
        for (auto& cell : row) {
            cell = 0;
        }
    }
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game.\n";
    // Cleanup game state if needed
}