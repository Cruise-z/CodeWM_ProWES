#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {
    // Initialize empty board with zeros
}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    // In a real implementation, this might initialize game state, etc.
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    // In a real implementation, this might clean up resources, etc.
}

void Game::play_turn(int position, int player_id) {
    // Validate position
    if (position < 0 || position >= 9) {
        std::cerr << "Invalid position: " << position << std::endl;
        return;
    }
    
    // Validate player_id
    if (player_id != 1 && player_id != 2) {
        std::cerr << "Invalid player ID: " << player_id << std::endl;
        return;
    }
    
    // Check if move is valid
    if (board[position] != 0) {
        std::cerr << "Position " << position << " already occupied!" << std::endl;
        return;
    }
    
    // Place mark
    board[position] = player_id;
    std::cout << "Player " << player_id << " placed mark at position " << position << std::endl;
}

bool Game::is_game_over() const {
    // Check for win
    if (rules.check_win(board)) {
        return true;
    }
    
    // Check for tie
    if (rules.is_board_full(board)) {
        return true;
    }
    
    return false;
}

int Game::get_winner() const {
    // Check if there's a winner
    if (!rules.check_win(board)) {
        return 0; // No winner
    }
    
    // Determine winner based on last move
    // This is a simplified version - in practice, you'd track who made the last move
    for (int i = 0; i < 9; ++i) {
        if (board[i] != 0) {
            return board[i];
        }
    }
    
    return 0; // Should not reach here if there's a winner
}