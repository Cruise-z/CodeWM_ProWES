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

bool Game::check_game_over() {
    // Check for win
    if (rules.check_win(board, 1) || rules.check_win(board, 2)) {
        return true;
    }
    
    // Check for draw (board full)
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            if (board[i][j] == 0) {
                return false;
            }
        }
    }
    
    return true;
}