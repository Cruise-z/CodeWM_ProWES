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
    // Game cleanup logic would go here
}

void Game::play_turn(int position) {
    // Basic validation for position
    if (position < 0 || position >= 9) {
        std::cerr << "Invalid position: " << position << std::endl;
        return;
    }
    
    // Check if position is already taken
    if (board[position] != 0) {
        std::cerr << "Position " << position << " is already taken!" << std::endl;
        return;
    }
    
    // For simplicity, we'll alternate players
    // In a real implementation, you'd track whose turn it is
    static bool player1_turn = true;
    
    if (player1_turn) {
        board[position] = 1; // Player 1 mark
        player1.place_mark(position);
    } else {
        board[position] = 2; // Player 2 mark
        player2.place_mark(position);
    }
    
    player1_turn = !player1_turn;
}

bool Game::is_game_over() const {
    // Check for win
    if (rules.check_win(board)) {
        return true;
    }
    
    // Check for draw (board full)
    if (rules.is_board_full(board)) {
        return true;
    }
    
    return false;
}