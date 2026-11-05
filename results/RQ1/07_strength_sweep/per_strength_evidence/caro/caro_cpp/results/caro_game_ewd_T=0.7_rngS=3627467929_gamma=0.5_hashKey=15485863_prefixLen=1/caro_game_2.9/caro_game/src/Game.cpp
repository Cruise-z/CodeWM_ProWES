#include "Game.h"
#include <iostream>

Game::Game() 
    : player1_(std::make_unique<Player>()) 
    , player2_(std::make_unique<Player>()) 
    , rules_(std::make_unique<Rules>()) {
}

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    // In a real implementation, this would initialize the game state
    // and potentially start the game loop
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    // In a real implementation, this would clean up resources
    // and possibly display final results
}