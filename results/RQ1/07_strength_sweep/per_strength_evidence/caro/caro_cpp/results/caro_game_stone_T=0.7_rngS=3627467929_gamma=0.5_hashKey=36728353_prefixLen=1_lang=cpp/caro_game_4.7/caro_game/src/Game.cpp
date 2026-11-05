#include "Game.h"
#include <iostream>

Game::Game() : player1_(), player2_(), rules_() {
    // Initialize the board with -1 to indicate empty positions
    board_.resize(9, -1);
}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Starting Tic Tac Toe game..." << std::endl;
    
    // Example game flow
    player1_.place_mark(0);
    player2_.place_mark(1);
    player1_.place_mark(4);
    player2_.place_mark(2);
    
    // Check if player1 wins
    if (rules_.check_win(player1_.get_marks())) {
        std::cout << "Player 1 wins!" << std::endl;
    } else {
        std::cout << "No winner yet." << std::endl;
    }
}

void Game::end_game() {
    std::cout << "Ending Tic Tac Toe game..." << std::endl;
}