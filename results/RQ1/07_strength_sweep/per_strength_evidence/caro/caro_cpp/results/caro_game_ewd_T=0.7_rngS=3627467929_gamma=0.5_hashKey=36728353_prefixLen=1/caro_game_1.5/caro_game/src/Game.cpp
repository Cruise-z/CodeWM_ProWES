#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {
    // Initialize empty board with zeros
}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    // In a more complex implementation, this might initialize game state
    // For now, we just print a message
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    // In a more complex implementation, this might clean up resources
    // For now, we just print a message
}

void Game::play_turn(int position, int player_id) {
    // Validate move
    if (position < 0 || position >= 9) {
        std::cout << "Invalid position!" << std::endl;
        return;
    }
    
    if (board[position] != 0) {
        std::cout << "Position already occupied!" << std::endl;
        return;
    }
    
    // Place mark on board
    board[position] = player_id;
    std::cout << "Player " << player_id << " placed mark at position " << position << std::endl;
}

bool Game::is_game_over() const {
    // Check for win or full board
    return rules.check_win(board) || rules.is_board_full(board);
}

int Game::get_winner() const {
    // Check if there's a winner
    if (rules.check_win(board)) {
        // For simplicity, assume player1 (id=1) wins if there's a win
        // In a real implementation, this would determine which player actually won
        return 1;
    }
    return 0; // No winner
}