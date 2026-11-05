#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {}

void Game::start_game() {
    std::cout << "Welcome to Tic Tac Toe!" << std::endl;
    display_board();
}

void Game::end_game() {
    std::cout << "Game over!" << std::endl;
}

void Game::display_board() const {
    std::cout << "\nCurrent board state:" << std::endl;
    for (int i = 0; i < 9; i++) {
        if (board[i] == 0) {
            std::cout << " . ";
        } else if (board[i] == 1) {
            std::cout << " X ";
        } else {
            std::cout << " O ";
        }
        
        if ((i + 1) % 3 == 0) {
            std::cout << std::endl;
        } else {
            std::cout << "|";
        }
    }
    std::cout << std::endl;
}

bool Game::make_move(int position, int player_id) {
    // Validate position
    if (position < 0 || position >= 9) {
        return false;
    }
    
    // Validate player_id
    if (player_id != 1 && player_id != 2) {
        return false;
    }
    
    // Check if position is already taken
    if (board[position] != 0) {
        return false;
    }
    
    // Make the move
    board[position] = player_id;
    return true;
}

bool Game::check_game_over() const {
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