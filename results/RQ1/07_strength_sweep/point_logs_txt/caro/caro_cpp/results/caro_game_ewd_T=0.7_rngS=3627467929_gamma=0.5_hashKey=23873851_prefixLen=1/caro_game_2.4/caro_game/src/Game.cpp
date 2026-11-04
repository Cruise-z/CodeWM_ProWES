#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {
    // Initialize empty board with 9 zeros representing empty positions
}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    // In a more complete implementation, this might initialize the game state
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    // In a more complete implementation, this might display final results
}

void Game::play_turn(int position) {
    // For simplicity, we'll assume player 1 always goes first (represented by 1)
    // and player 2 goes second (represented by 2)
    
    // Validate position
    if (position < 0 || position >= 9) {
        std::cout << "Invalid position!" << std::endl;
        return;
    }
    
    // Check if position is already occupied
    if (board[position] != 0) {
        std::cout << "Position already occupied!" << std::endl;
        return;
    }
    
    // Place mark (player 1 = 1, player 2 = 2)
    static int current_player = 1;
    board[position] = current_player;
    
    // Switch to next player
    current_player = (current_player == 1) ? 2 : 1;
}

bool Game::check_winner() {
    return rules.check_win(board);
}