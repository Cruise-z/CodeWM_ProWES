#include "Game.h"
#include <iostream>

Game::Game() : game_over(false), current_player(1) {
    // Initialize the board with zeros (empty positions)
    board.fill(0);
}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Welcome to Tic Tac Toe!" << std::endl;
    std::cout << "Player 1 is X, Player 2 is O" << std::endl;
    std::cout << "Enter position (0-8) to place your mark:" << std::endl;
}

void Game::end_game() {
    std::cout << "Thanks for playing!" << std::endl;
}

void Game::play_turn(int position) {
    // Validate move
    if (!rules.is_valid_move(board, position)) {
        std::cout << "Invalid move! Try again." << std::endl;
        return;
    }
    
    // Place mark on board
    board[position] = current_player;
    
    // Check for win
    if (rules.check_win(board, current_player)) {
        std::cout << "Player " << current_player << " wins!" << std::endl;
        game_over = true;
        return;
    }
    
    // Check for draw
    if (rules.check_draw(board)) {
        std::cout << "It's a draw!" << std::endl;
        game_over = true;
        return;
    }
    
    // Switch player
    current_player = (current_player == 1) ? 2 : 1;
}