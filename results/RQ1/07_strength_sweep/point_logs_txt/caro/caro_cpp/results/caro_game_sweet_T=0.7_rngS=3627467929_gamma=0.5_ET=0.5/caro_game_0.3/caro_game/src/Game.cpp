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
    
    // For simplicity, we'll alternate players
    // In a real implementation, this would be managed by the game controller
    static bool player1_turn = true;
    
    // Place mark on the board
    if (player1_turn) {
        board[position] = 1;  // Player1 mark
        player1_turn = false;
    } else {
        board[position] = 2;  // Player2 mark
        player1_turn = true;
    }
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