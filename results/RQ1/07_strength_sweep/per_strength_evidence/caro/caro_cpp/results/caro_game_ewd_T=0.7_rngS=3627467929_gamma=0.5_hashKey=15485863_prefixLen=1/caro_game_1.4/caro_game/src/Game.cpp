#include "Game.h"

Game::Game() : player1(std::make_unique<Player>()), 
               player2(std::make_unique<Player>()), 
               rules(std::make_unique<Rules>()) {}

void Game::start_game() {
    // Game initialization logic would go here
    // For now, we just create the players and rules objects
}

void Game::end_game() {
    // Game cleanup logic would go here
    // For now, we just let the unique_ptr objects handle cleanup
}