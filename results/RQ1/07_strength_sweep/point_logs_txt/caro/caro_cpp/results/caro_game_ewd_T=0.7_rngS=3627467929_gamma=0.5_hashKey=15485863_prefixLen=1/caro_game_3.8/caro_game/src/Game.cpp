#include "Game.h"
#include <iostream>

Game::Game() 
    : player1_(std::make_unique<Player>(1)),
      player2_(std::make_unique<Player>(2)),
      rules_(std::make_unique<Rules>()) {
}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    
    // Initialize the game board
    rules_->initialize_board();
    
    // In a full implementation, this would contain the main game loop
    // For this minimal implementation, we just show the game has started
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
}