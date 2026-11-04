#include "Game.h"
#include <iostream>

// Constructor
Game::Game() : player1_(), player2_(), rules_() {
    // Initialize empty board
    board_.resize(9, 0);
}

// Destructor
Game::~Game() = default;

// Start the game
void Game::start_game() {
    std::cout << "Starting Tic Tac Toe game...\n";
    
    // Example gameplay loop
    bool game_over = false;
    int current_player = 1; // Player 1 starts
    
    while (!game_over) {
        // Display current board state
        std::cout << "Current board:\n";
        for (int i = 0; i < 9; i++) {
            if (board_[i] == 0) {
                std::cout << "- ";
            } else if (board_[i] == 1) {
                std::cout << "X ";
            } else {
                std::cout << "O ";
            }
            
            if ((i + 1) % 3 == 0) {
                std::cout << "\n";
            }
        }
        std::cout << "\n";
        
        // Get player's move (simplified for this example)
        std::cout << "Player " << current_player << "'s turn.\n";
        std::cout << "Enter position (0-8): ";
        
        int position;
        std::cin >> position;
        
        // Validate and place mark
        if (position >= 0 && position < 9 && board_[position] == 0) {
            if (current_player == 1) {
                player1_.place_mark(position);
            } else {
                player2_.place_mark(position);
            }
            
            // Update board state
            board_[position] = current_player;
            
            // Check for win
            if (rules_.check_win(board_.data(), current_player)) {
                std::cout << "Player " << current_player << " wins!\n";
                game_over = true;
            } else {
                // Switch player
                current_player = (current_player == 1) ? 2 : 1;
            }
        } else {
            std::cout << "Invalid move! Try again.\n";
        }
    }
}

// End the game
void Game::end_game() {
    std::cout << "Ending Tic Tac Toe game...\n";
}