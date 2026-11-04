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
 * Initializes the game and begins the gameplay loop
 */
void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the basic workflow
    player1_->place_mark(4); // Example: player 1 places mark at center
    player2_->place_mark(0); // Example: player 2 places mark at top-left
    bool win = rules_->check_win();
    if (win) {
        std::cout << "A player has won!" << std::endl;
    } else {
        std::cout << "Game continues..." << std::endl;
    }
}

/**
 * @brief End the game execution
 * 
 * Cleans up resources and ends the game
 */
void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
}