#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {
    // Initialize empty board with 9 positions (0-8)
    // 0 represents empty cell
    // 1 represents player1 mark
    // 2 represents player2 mark
}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    // Game initialization logic would go here
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    // Cleanup and finalization logic would go here
}

void Game::play_turn(int position) {
    // Basic validation for position
    if (position < 0 || position >= 9) {
        std::cerr << "Invalid position!" << std::endl;
        return;
    }
    
    // Check if position is already occupied
    if (board[position] != 0) {
        std::cerr << "Position already occupied!" << std::endl;
        return;
    }
    
    // For simplicity, alternate between players
    // In a real implementation, this would be managed by game state
    static int current_player = 1; // Start with player1
    
    // Place mark on the board
    board[position] = current_player;
    
    // Switch player for next turn
    current_player = (current_player == 1) ? 2 : 1;
}

bool Game::is_game_over() const {
    // Check win conditions
    if (rules.check_win(board)) {
        return true;
    }
    
    // Check if board is full
    if (rules.is_board_full(board)) {
        return true;
    }
    
    return false;
}