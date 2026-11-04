#include "Game.h"
#include <iostream>
#include <vector>

Game::Game() : board(9, 0) {}

void Game::start_game() {
    std::cout << "Welcome to Tic Tac Toe!" << std::endl;
    display_board();
    
    // Game loop would go here in a more complete implementation
    // For now, we'll just show the initial board
}

void Game::end_game() {
    std::cout << "Game Over!" << std::endl;
}

void Game::display_board() const {
    std::cout << "\nCurrent board state:" << std::endl;
    for (int i = 0; i < 9; i += 3) {
        std::cout << " " << (board[i] == 0 ? " " : (board[i] == 1 ? "X" : "O"))
                  << " | " << (board[i+1] == 0 ? " " : (board[i+1] == 1 ? "X" : "O"))
                  << " | " << (board[i+2] == 0 ? " " : (board[i+2] == 1 ? "X" : "O")) << std::endl;
        if (i < 6) {
            std::cout << "---|---|---" << std::endl;
        }
    }
    std::cout << std::endl;
}

bool Game::make_move(int position, int player_id) {
    // Validate position
    if (!rules.is_valid_position(position)) {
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
    // Check for a winner
    if (rules.check_win(board)) {
        return true;
    }
    
    // Check for a draw
    if (rules.check_draw(board)) {
        return true;
    }
    
    return false;
}