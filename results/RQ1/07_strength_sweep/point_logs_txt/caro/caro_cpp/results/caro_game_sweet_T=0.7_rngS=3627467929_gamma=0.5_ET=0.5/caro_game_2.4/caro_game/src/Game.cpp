#include "Game.h"
#include <iostream>

Game::Game() : board(3, std::vector<int>(3, 0)) {}

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // Initialize the game state
    for (auto& row : board) {
        for (auto& cell : row) {
            cell = 0; // 0 represents an empty cell
        }
    }
    
    // Game loop would go here in a more complete implementation
    // For now, we just initialize the board
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
    // Cleanup resources if needed
}