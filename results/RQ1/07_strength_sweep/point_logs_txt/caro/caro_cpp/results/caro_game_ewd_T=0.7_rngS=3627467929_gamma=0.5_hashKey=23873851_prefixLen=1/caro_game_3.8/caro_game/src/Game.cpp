#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {
    // Initialize the board with zeros (empty cells)
}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Starting Tic Tac Toe game..." << std::endl;
    // Game initialization logic can go here
}

void Game::end_game() {
    std::cout << "Ending Tic Tac Toe game..." << std::endl;
    // Game cleanup logic can go here
}

void Game::play_turn(int position) {
    // For simplicity, we'll assume player 1 is always playing first
    // In a real implementation, you'd want to track whose turn it is
    if (position >= 0 && position < 9 && board[position] == 0) {
        // Place mark (1 for player 1, 2 for player 2)
        // For now we'll just place a mark for player 1
        board[position] = 1;
    } else {
        std::cout << "Invalid move!" << std::endl;
    }
}

bool Game::check_game_over() {
    // Check for win or draw conditions
    return rules.check_win(board) || rules.check_draw(board);
}