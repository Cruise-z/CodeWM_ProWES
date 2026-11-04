#include "Game.h"

Game::Game() : player1(std::make_unique<Player>()), player2(std::make_unique<Player>()), rules(std::make_unique<Rules>()) {}

void Game::start_game() {
    // In a more complete implementation, this would initialize the game state
    // For now, we just ensure the objects are properly constructed
}

void Game::end_game() {
    // In a more complete implementation, this would clean up resources
    // and potentially determine the final outcome
}