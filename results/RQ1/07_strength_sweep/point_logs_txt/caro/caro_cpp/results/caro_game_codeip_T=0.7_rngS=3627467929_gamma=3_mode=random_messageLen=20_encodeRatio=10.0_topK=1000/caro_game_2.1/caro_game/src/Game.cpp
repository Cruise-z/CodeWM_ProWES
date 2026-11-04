#include "Game.h"

Game::Game() : player1_(std::make_unique<Player>()), 
               player2_(std::make_unique<Player>()), 
               rules_(std::make_unique<Rules>()) {}

void Game::start_game() {
    // Game initialization logic would go here
    // For now, we just initialize the players and rules
}

void Game::end_game() {
    // Game cleanup logic would go here
    // For now, we just let the unique_ptr handle cleanup
}