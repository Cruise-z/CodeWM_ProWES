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
 * Initializes the game state and begins the game loop.
 */
void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    
    // Example game flow
    player1_->place_mark(0);
    player2_->place_mark(1);
    player1_->place_mark(2);
    
    // Check for win condition
    if (rules_->check_win()) {
        std::cout << "We have a winner!" << std::endl;
    } else if (rules_->check_draw()) {
        std::cout << "The game is a draw." << std::endl;
    } else {
        std::cout << "Game continues..." << std::endl;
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