#include "Game.h"
#include <iostream>

// Constructor
Game::Game() : player1_(), player2_(), rules_() {
    // Initialize an empty board with 9 positions (3x3 grid)
    board_.resize(9, 0);
}

// Destructor
Game::~Game() = default;

// Start the game
void Game::start_game() {
    std::cout << "Starting Tic Tac Toe game...\n";
    
    // Game loop - for demonstration purposes, we'll just make a few moves
    // In a real implementation, this would involve user input or AI decisions
    
    // Player 1's turn
    if (player1_.place_mark(board_, 0, 1)) {
        std::cout << "Player 1 placed mark at position 0\n";
    }
    
    // Player 2's turn
    if (player2_.place_mark(board_, 1, 2)) {
        std::cout << "Player 2 placed mark at position 1\n";
    }
    
    // Check if player 1 has won
    if (rules_.check_win(board_, 1)) {
        std::cout << "Player 1 wins!\n";
    }
    
    // Check if player 2 has won
    if (rules_.check_win(board_, 2)) {
        std::cout << "Player 2 wins!\n";
    }
    
    // Check if the game is a draw
    if (rules_.is_draw(board_)) {
        std::cout << "Game is a draw!\n";
    }
}

// End the game
void Game::end_game() {
    std::cout << "Ending Tic Tac Toe game.\n";
}