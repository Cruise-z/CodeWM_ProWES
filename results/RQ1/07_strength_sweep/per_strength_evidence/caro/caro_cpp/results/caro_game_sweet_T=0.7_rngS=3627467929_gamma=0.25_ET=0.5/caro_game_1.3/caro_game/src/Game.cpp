#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {
    // Initialize empty board with zeros
}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // Game initialization logic would go here
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
    // Game cleanup logic would go here
}

void Game::play_turn(int position, int player_id) {
    // Validate move
    if (rules.is_valid_move(board, position)) {
        board[position] = player_id;
        std::cout << "Player " << player_id << " placed mark at position " << position << std::endl;
    } else {
        std::cout << "Invalid move at position " << position << std::endl;
    }
}

bool Game::is_game_over() {
    // Check for win
    if (rules.check_win(board, 1) || rules.check_win(board, 2)) {
        return true;
    }
    
    // Check for draw
    if (rules.is_board_full(board)) {
        return true;
    }
    
    return false;
}