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
    
    // Initialize the game board
    rules_->set_current_player(1);
    
    // Example gameplay loop - in a real implementation this would be more complex
    // For now, we'll just demonstrate the interaction between components
    std::cout << "Player 1's turn." << std::endl;
    player1_->place_mark(4); // Place mark at center position
    
    std::cout << "Player 2's turn." << std::endl;
    player2_->place_mark(0); // Place mark at top-left position
    
    // Check for win condition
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
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
}