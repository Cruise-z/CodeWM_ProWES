#include "Game.h"
#include <iostream>

Game::Game() : current_player_(1) {
    initialize_board();
}

Game::~Game() = default;

void Game::initialize_board() {
    // Initialize the 3x3 board with all zeros (empty cells)
    for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 3; ++j) {
            board_[i][j] = 0;
        }
    }
}

void Game::display_board() const {
    std::cout << "\nCurrent board:\n";
    for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 3; ++j) {
            if (board_[i][j] == 0) {
                std::cout << " . ";
            } else if (board_[i][j] == 1) {
                std::cout << " X ";
            } else {
                std::cout << " O ";
            }
        }
        std::cout << "\n";
    }
    std::cout << "\n";
}

bool Game::get_player_move(int player_id) {
    int row, col;
    
    std::cout << "Player " << player_id << "'s turn.\n";
    std::cout << "Enter row (0-2): ";
    std::cin >> row;
    std::cout << "Enter column (0-2): ";
    std::cin >> col;
    
    return process_move(row, col, player_id);
}

bool Game::process_move(int row, int col, int player_id) {
    // Validate input range
    if (row < 0 || row > 2 || col < 0 || col > 2) {
        std::cout << "Invalid position! Row and column must be between 0 and 2.\n";
        return false;
    }
    
    // Check if cell is already occupied
    if (board_[row][col] != 0) {
        std::cout << "Position already occupied! Try another one.\n";
        return false;
    }
    
    // Place the player's mark on the board
    board_[row][col] = player_id;
    return true;
}

bool Game::is_game_over() const {
    // Check for a win
    if (rules_.check_win(board_, 1) || rules_.check_win(board_, 2)) {
        return true;
    }
    
    // Check for a draw
    if (rules_.is_draw(board_)) {
        return true;
    }
    
    return false;
}

int Game::get_winner() const {
    if (rules_.check_win(board_, 1)) {
        return 1;
    } else if (rules_.check_win(board_, 2)) {
        return 2;
    }
    return 0; // No winner yet
}

void Game::start_game() {
    std::cout << "Welcome to Tic Tac Toe!\n";
    
    while (!is_game_over()) {
        display_board();
        
        // Get player move and validate it
        while (!get_player_move(current_player_)) {
            // Loop until valid move is made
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

void Game::end_game() {
    std::cout << "Game ended.\n";
}