#include "Game.h"
#include <iostream>
#include <vector>

Game::Game() : board(9, 0) {}

void Game::start_game() {
    std::cout << "Welcome to Tic Tac Toe!" << std::endl;
    display_board();
}

void Game::end_game() {
    std::cout << "Game Over!" << std::endl;
}

void Game::display_board() const {
    std::cout << "\nCurrent board state:\n";
    for (int i = 0; i < 9; i += 3) {
        for (int j = 0; j < 3; j++) {
            if (board[i + j] == 0) {
                std::cout << " . ";
            } else if (board[i + j] == 1) {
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
    // Validate position
    if (position < 0 || position >= 9) {
        return false;
    }
    
    // Check if position is already taken
    if (board[position] != 0) {
        return false;
    }
    
    // Place the mark
    board[position] = player_id;
    
    // Display updated board
    display_board();
    
    return true;
}

bool Game::check_game_over() const {
    return rules.check_win(board);
}