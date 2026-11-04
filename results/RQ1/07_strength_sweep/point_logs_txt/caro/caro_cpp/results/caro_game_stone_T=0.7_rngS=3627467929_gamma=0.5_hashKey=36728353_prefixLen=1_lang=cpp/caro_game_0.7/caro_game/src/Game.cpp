#include "Game.h"
#include <iostream>

Game::Game() 
    : player1_(std::make_unique<Player>()),
      player2_(std::make_unique<Player>()),
      rules_(std::make_unique<Rules>()) {}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    // In a real implementation, this might initialize the game state,
    // reset the board, or handle other setup tasks
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    // In a real implementation, this might clean up resources,
    // display final scores, or handle other teardown tasks
}