#include "Game.h"
#include <iostream>

Game::Game() : board(3, std::vector<int>(3, 0)) {}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    display_board();
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
}

void Game::display_board() const {
    std::cout << "Current board state:" << std::endl;
    for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 3; ++j) {
            std::cout << board[i][j] << " ";
        }
        std::cout << std::endl;
    }
}

bool Game::make_move(int position, int player_id) {
    if (position < 0 || position > 8) {
        return false;
    }
    
    int row = position / 3;
    int col = position % 3;
    
    if (board[row][col] != 0) {
        return false;
    }
    
    board[row][col] = player_id;
    return true;
}

bool Game::check_game_over() const {
    // Check rows
    for (int i = 0; i < 3; ++i) {
        if (board[i][0] != 0 && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; ++i) {
        if (board[0][i] != 0 && board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
            return true;
        }
    }
    
    // Check diagonals
    if (board[0][0] != 0 && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
        return true;
    }
    
    if (board[0][2] != 0 && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
        return true;
    }
    
    // Check for draw (board full)
    for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 3; ++j) {
            if (board[i][j] == 0) {
                return false;
            }
        }
    }
    
    return true; // Draw
}