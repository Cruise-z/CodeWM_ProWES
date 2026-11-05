#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Starts the game execution
 * 
 * Initializes the game state and begins the gameplay loop.
 * This method should be called before any other game operations.
 */
void Game::start_game() {
    // Initialize players and rules
    player1_ = new Player();
    player2_ = new Player();
    rules_ = new Rules();
    
    std::cout << "Game started successfully." << std::endl;
    
    // Example game flow
    player1_->place_mark(0);
    player2_->place_mark(1);
    
    // Check for win condition
    if (rules_->check_win()) {
        std::cout << "We have a winner!" << std::endl;
    } else {
        std::cout << "No winner yet." << std::endl;
    }
}

/**
 * @brief Ends the game execution
 * 
 * Cleans up resources and finalizes the game state.
 * Should be called when the game is concluded.
 */
void Game::end_game() {
    // Clean up dynamically allocated memory
    delete player1_;
    delete player2_;
    delete rules_;
    
    std::cout << "Game ended successfully." << std::endl;
}