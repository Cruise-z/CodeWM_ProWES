#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {
    // Initialize the board with zeros (empty cells)
}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    // In a more complete implementation, this might initialize game state
    // or display initial board state
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    // In a more complete implementation, this might display final results
    // or clean up resources
}

void Game::play_turn(int position) {
    // In a real implementation, this would handle player turns
    // For now, we'll just validate the position and update the board
    if (rules.is_valid_position(position, board)) {
        board[position] = 1; // Assuming 1 represents player 1's mark
        std::cout << "Position " << position << " played." << std::endl;
    } else {
        std::cout << "Invalid move at position " << position << std::endl;
    }
}

bool Game::is_game_over() {
    // Check for win or draw conditions
    return rules.check_win(board) || rules.is_draw(board);
}