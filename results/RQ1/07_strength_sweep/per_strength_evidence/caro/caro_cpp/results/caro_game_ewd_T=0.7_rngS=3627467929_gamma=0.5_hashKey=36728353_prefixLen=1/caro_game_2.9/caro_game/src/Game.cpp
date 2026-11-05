#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <memory>

/**
 * @brief Construct a new Game object
 */
Game::Game() : player1_(std::make_unique<Player>()),
               player2_(std::make_unique<Player>()),
               rules_(std::make_unique<Rules>()) {}

/**
 * @brief Destroy the Game object
 */
Game::~Game() = default;

/**
 * @brief Start the game execution
 * 
 * Initializes the game state and begins the gameplay loop.
 */
void Game::start_game() {
    // Initialize the game board
    for (int i = 0; i < Rules::BOARD_SIZE; ++i) {
        rules_->set_mark(i, 0); // Reset all positions to empty (0)
    }
    
    // Game loop would go here in a full implementation
    // For now, just initialize the board
}

/**
 * @brief End the game execution
 * 
 * Cleans up resources and finalizes the game state.
 */
void Game::end_game() {
    // Cleanup would happen here in a full implementation
    // For now, the unique_ptr automatically handles cleanup
}