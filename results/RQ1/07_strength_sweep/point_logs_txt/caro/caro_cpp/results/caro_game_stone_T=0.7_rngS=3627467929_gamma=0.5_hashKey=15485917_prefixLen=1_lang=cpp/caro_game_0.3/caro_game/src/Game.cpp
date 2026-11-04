#include "Game.h"
#include <iostream>

Game::Game() : board(3, std::vector<int>(3, 0)) {}

void Game::start_game() {
    std::cout << "Welcome to Tic Tac Toe!\n";
    display_board();
}

void Game::end_game() {
    std::cout << "Thanks for playing!\n";
}

void Game::display_board() {
    std::cout << "\nCurrent board:\n";
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            if (board[i][j] == 0) {
                std::cout << " . ";
            } else if (board[i][j] == 1) {
                std::cout << " X ";
            } else {
                std::cout << " O ";
            }
        }
        std::cout << "\n";
    }
    std::cout << "\n";
}

bool Game::make_move(int position, int player_id) {
    if (position < 1 || position > 9) {
        return false;
    }
    
    int row = (position - 1) / 3;
    int col = (position - 1) % 3;
    
    if (board[row][col] != 0) {
        return false;
    }
    
    board[row][col] = player_id;
    return true;
}

bool Game::check_game_over() {
    return rules.check_win(board, 1) || rules.check_win(board, 2);
}