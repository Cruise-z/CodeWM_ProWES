#include "Game.h"
#include <iostream>
#include <algorithm>

Game::Game() : board(9, 0) {}

void Game::start_game() {
    std::cout << "Welcome to Tic Tac Toe!\n";
    display_board();
}

void Game::end_game() {
    std::cout << "Game ended.\n";
}

void Game::display_board() const {
    std::cout << "\nCurrent board:\n";
    for (int i = 0; i < 9; i += 3) {
        for (int j = 0; j < 3; j++) {
            int pos = i + j;
            if (board[pos] == 0) {
                std::cout << " " << pos + 1 << " ";
            } else if (board[pos] == 1) {
                std::cout << " X ";
            } else {
                std::cout << " O ";
            }
            if (j < 2) std::cout << "|";
        }
        std::cout << "\n";
        if (i < 6) std::cout << "---|---|---\n";
    }
    std::cout << "\n";
}

bool Game::make_move(int position, int player_id) {
    // Validate position
    if (position < 1 || position > 9) {
        std::cout << "Invalid position. Please choose a position between 1 and 9.\n";
        return false;
    }
    
    int index = position - 1;
    
    // Check if position is already taken
    if (board[index] != 0) {
        std::cout << "Position already taken. Please choose another position.\n";
        return false;
    }
    
    // Place the mark
    board[index] = player_id;
    return true;
}

bool Game::check_game_end() const {
    // Check for win
    if (rules.check_win(board, 1) || rules.check_win(board, 2)) {
        return true;
    }
    
    // Check for draw
    if (rules.check_draw(board)) {
        return true;
    }
    
    return false;
}