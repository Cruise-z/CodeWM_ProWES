#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {
    // Initialize empty board with 9 positions (0-8)
    // 0 represents empty cell
    // 1 represents player1 mark
    // 2 represents player2 mark
}

void Game::start_game() {
    std::cout << "Starting Tic Tac Toe game..." << std::endl;
    
    // Game loop would go here in a full implementation
    // For now, we'll just show the initial state
    std::cout << "Initial board state:" << std::endl;
    for (int i = 0; i < 9; ++i) {
        if (board[i] == 0) {
            std::cout << "_ ";
        } else if (board[i] == 1) {
            std::cout << "X ";
        } else {
            std::cout << "O ";
        }
        if ((i + 1) % 3 == 0) {
            std::cout << std::endl;
        }
    }
    std::cout << std::endl;
}

void Game::end_game() {
    std::cout << "Ending Tic Tac Toe game." << std::endl;
}