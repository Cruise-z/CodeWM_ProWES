#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 * 
 * @param p1 Reference to the first player
 * @param p2 Reference to the second player
 * @param r Reference to the rules engine
 */
Game::Game(Player& p1, Player& p2, Rules& r) 
    : player1(p1), player2(p2), rules(r) {}

/**
 * @brief Start the game execution
 * 
 * Initializes the game and begins the gameplay loop
 */
void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // In a more complex implementation, this would contain the main game loop
    // For now, we'll just indicate the game has started
}

/**
 * @brief End the game execution
 * 
 * Cleans up resources and finalizes the game state
 */
void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
    // In a more complex implementation, this would handle cleanup
    // For now, we'll just indicate the game has ended
}