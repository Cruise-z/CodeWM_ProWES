#include "Game.h"

Game::Game() : player1(std::make_unique<Player>()), 
               player2(std::make_unique<Player>()), 
               rules(std::make_unique<Rules>()) {}

void Game::start_game() {
    // In a more complete implementation, this would initialize the game state
    // and potentially start the game loop
}

void Game::end_game() {
    // In a more complete implementation, this would clean up resources
    // and potentially display final results
}