#include "Game.h"
#include <iostream>

Game::Game() = default;

void Game::start_game() {
    std::cout << "Game started" << std::endl;
    // In a more complete implementation, this would initialize the game state
    // and potentially begin the game loop
}

void Game::end_game() {
    std::cout << "Game ended" << std::endl;
    // In a more complete implementation, this would clean up resources
    // and potentially display final game results
}