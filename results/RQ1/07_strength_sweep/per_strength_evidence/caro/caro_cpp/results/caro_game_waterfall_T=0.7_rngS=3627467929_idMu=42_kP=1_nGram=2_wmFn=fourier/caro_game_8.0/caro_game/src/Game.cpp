#include "Game.h"
#include <iostream>

// Constructor
Game::Game() : player1_(), player2_(), rules_() {
    // Initialize empty board
    board_.assign(9, 0);
}

// Destructor
Game::~Game() = default;

// Start the game
void Game::start_game() {
    std::cout << "Starting Tic Tac Toe game...\n";
    
    // Game loop would go here in a more complete implementation
    // For now, we'll just demonstrate the basic workflow
    player1_.place_mark(board_, 0, 1);
    player2_.place_mark(board_, 1, 2);
    
    // Check if there's a winner
    if (rules_.check_win(board_, 1)) {
        std::cout << "Player 1 wins!\n";
    } else if (rules_.check_win(board_, 2)) {
        std::cout << "Player 2 wins!\n";
    } else if (rules_.check_draw(board_)) {
        std::cout << "It's a draw!\n";
    }
}

// End the game
void Game::end_game() {
    std::cout << "Ending Tic Tac Toe game.\n";
}