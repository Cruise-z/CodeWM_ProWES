#include "Game.h"
#include <iostream>

Game::Game() : board(3, std::vector<int>(3, 0)) {}

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game...\n";
    // Initialize game state
    for (auto& row : board) {
        for (auto& cell : row) {
            cell = 0;
        }
    }
    
    // Game loop would go here in a full implementation
    // For now, we'll just demonstrate the basic flow
    Player player1;
    Player player2;
    
    // Example moves
    player1.place_mark(0);
    player2.place_mark(4);
    
    // Check win condition
    if (rules.check_win(board, 1)) {
        std::cout << "Player 1 wins!\n";
    } else if (rules.check_win(board, 2)) {
        std::cout << "Player 2 wins!\n";
    } else {
        std::cout << "Game continues...\n";
    }
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game.\n";
}