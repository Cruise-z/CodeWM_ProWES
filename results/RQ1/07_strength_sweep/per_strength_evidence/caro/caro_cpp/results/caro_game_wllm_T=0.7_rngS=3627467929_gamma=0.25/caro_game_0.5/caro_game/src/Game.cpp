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
    // Simple turn playing logic
    // In a real implementation, this would involve:
    // 1. Validating the position
    // 2. Checking if the cell is empty
    // 3. Placing the appropriate mark (player1 or player2)
    // 4. Checking for win/draw conditions
    
    if (position >= 0 && position < 9 && board[position] == 0) {
        // Assuming player1 plays first (odd turns) and player2 plays second (even turns)
        // This is a simplified version - in practice you'd track whose turn it is
        board[position] = 1; // Place player1's mark
    }
}

bool Game::is_game_over() const {
    // Check win conditions
    if (rules.check_win(board)) {
        return true;
    }
    
    // Check draw condition (board full)
    if (rules.is_board_full(board)) {
        return true;
    }
    
    return false;
}