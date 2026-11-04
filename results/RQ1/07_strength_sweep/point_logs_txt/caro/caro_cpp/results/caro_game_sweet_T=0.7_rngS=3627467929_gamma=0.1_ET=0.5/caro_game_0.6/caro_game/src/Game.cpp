#include "Game.h"
#include <iostream>

Game::Game() : board(3, std::vector<int>(3, 0)) {}

void Game::start_game() {
    std::cout << "Welcome to Tic Tac Toe!" << std::endl;
    display_board();
}

void Game::end_game() {
    std::cout << "Game Over!" << std::endl;
}

void Game::display_board() {
    std::cout << "\nCurrent board state:" << std::endl;
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            if (board[i][j] == 0) {
                std::cout << " _ ";
            } else if (board[i][j] == 1) {
                std::cout << " X ";
            } else {
                std::cout << " O ";
            }
        }
        std::cout << std::endl;
    }
    std::cout << std::endl;
}

bool Game::make_move(int player_id, int position) {
    // Convert position to row and column (assuming positions 1-9)
    int row = (position - 1) / 3;
    int col = (position - 1) % 3;
    
    // Check if position is valid and empty
    if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == 0) {
        board[row][col] = player_id;
        return true;
    }
    return false;
}

bool Game::check_game_over() {
    // Check for win
    if (rules.check_win(board, 1) || rules.check_win(board, 2)) {
        return true;
    }
    
    // Check for draw (board full)
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            if (board[i][j] == 0) {
                return false; // Game not over yet
            }
        }
    }
    
    // Board is full, game is a draw
    return true;
}