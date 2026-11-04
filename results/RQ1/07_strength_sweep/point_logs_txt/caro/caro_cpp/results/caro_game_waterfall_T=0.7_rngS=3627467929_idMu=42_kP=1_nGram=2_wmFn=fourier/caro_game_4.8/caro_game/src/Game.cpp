#include "Game.h"
#include <iostream>

// Constructor
Game::Game() : current_player_(1) {
    initialize_board();
}

// Destructor
Game::~Game() = default;

// Initialize the game board with empty cells (0 represents empty)
void Game::initialize_board() {
    for (auto& row : board_) {
        for (auto& cell : row) {
            cell = 0;
        }
    }
}

// Display the current game board
void Game::display_board() const {
    std::cout << "\nCurrent board:\n";
    for (const auto& row : board_) {
        for (const auto& cell : row) {
            if (cell == 0) {
                std::cout << "- ";
            } else if (cell == 1) {
                std::cout << "X ";
            } else {
                std::cout << "O ";
            }
        }
        std::cout << "\n";
    }
    std::cout << "\n";
}

// Get player's move and validate it
bool Game::get_player_move(int player_id) {
    int row, col;
    
    std::cout << "Player " << player_id << ", enter your move (row and column): ";
    std::cin >> row >> col;
    
    // Validate input range
    if (row < 0 || row > 2 || col < 0 || col > 2) {
        std::cout << "Invalid position! Row and column must be between 0 and 2.\n";
        return false;
    }
    
    // Validate that the position is empty
    if (board_[row][col] != 0) {
        std::cout << "Position already taken!\n";
        return false;
    }
    
    return process_move(row, col, player_id);
}

// Process a player's move
bool Game::process_move(int row, int col, int player_id) {
    board_[row][col] = player_id;
    return true;
}

// Check if the game has ended (win or draw)
bool Game::is_game_over() const {
    return rules_.check_win(board_, 1) || rules_.check_win(board_, 2) || rules_.is_draw(board_);
}

// Determine the winner
int Game::get_winner() const {
    if (rules_.check_win(board_, 1)) {
        return 1;
    } else if (rules_.check_win(board_, 2)) {
        return 2;
    }
    return 0; // No winner yet
}

// Start the game
void Game::start_game() {
    std::cout << "Welcome to Tic Tac Toe!\n";
    
    while (!is_game_over()) {
        display_board();
        
        // Get and process player move
        if (!get_player_move(current_player_)) {
            continue; // Try again
        }
        
        // Switch player turn
        current_player_ = (current_player_ == 1) ? 2 : 1;
    }
    
    // Display final board
    display_board();
    
    // Determine and announce winner
    int winner = get_winner();
    if (winner != 0) {
        std::cout << "Player " << winner << " wins!\n";
    } else {
        std::cout << "It's a draw!\n";
    }
}

// End the game
void Game::end_game() {
    std::cout << "Game ended.\n";
}