#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 */
Game::Game() : player1_(new Player()), player2_(new Player()), rules_(new Rules()) {}

/**
 * @brief Destroy the Game object
 */
Game::~Game() {
    delete player1_;
    delete player2_;
    delete rules_;
}

/**
 * @brief Start the game execution
 * 
 * Initializes the game state and begins the gameplay loop.
 */
void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    
    // Initialize the board
    for (int i = 0; i < Rules::BOARD_SIZE; ++i) {
        rules_->place_mark(i, ' ');
    }
    
    // Example game flow
    player1_->place_mark(4);  // Center position
    player2_->place_mark(0);  // Top-left position
    
    // Check for win
    if (rules_->check_win()) {
        std::cout << "We have a winner!" << std::endl;
    } else {
        std::cout << "No winner yet." << std::endl;
    }
}

/**
 * @brief End the game execution
 * 
 * Cleans up resources and finalizes the game state.
 */
void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game..." << std::endl;
}