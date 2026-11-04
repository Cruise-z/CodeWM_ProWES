#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {}

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    
    // Initialize the game board
    for (int i = 0; i < 9; ++i) {
        board[i] = 0;
    }
    
    // Game loop
    bool game_over = false;
    int current_player = 1; // Player 1 starts
    
    while (!game_over) {
        // Display the current board state
        std::cout << "Current board:" << std::endl;
        for (int i = 0; i < 9; ++i) {
            if (board[i] == 0) {
                std::cout << "- ";
            } else if (board[i] == 1) {
                std::cout << "X ";
            } else {
                std::cout << "O ";
            }
            
            if ((i + 1) % 3 == 0) {
                std::cout << std::endl;
            }
        }
        
        // Get player input
        int position;
        std::cout << "Player " << current_player << ", enter position (0-8): ";
        std::cin >> position;
        
        // Validate and play the turn
        if (position >= 0 && position < 9 && board[position] == 0) {
            play_turn(position, current_player);
            
            // Check if game is over
            if (check_game_over()) {
                game_over = true;
            } else {
                // Switch player
                current_player = (current_player == 1) ? 2 : 1;
            }
        } else {
            std::cout << "Invalid move! Try again." << std::endl;
        }
    }
}

void Game::end_game() {
    std::cout << "Game ended." << std::endl;
}

void Game::play_turn(int position, int player_id) {
    board[position] = player_id;
}

bool Game::check_game_over() {
    // Check for win
    if (rules.check_win(board, 1)) {
        std::cout << "Player 1 wins!" << std::endl;
        return true;
    } else if (rules.check_win(board, 2)) {
        std::cout << "Player 2 wins!" << std::endl;
        return true;
    }
    
    // Check for draw
    if (rules.check_draw(board)) {
        std::cout << "It's a draw!" << std::endl;
        return true;
    }
    
    return false;
}