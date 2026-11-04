#include "Game.h"
#include <iostream>

Game::Game() 
    : player1_(std::make_unique<Player>()),
      player2_(std::make_unique<Player>()),
      rules_(std::make_unique<Rules>()) {}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Starting Tic Tac Toe game..." << std::endl;
    // In a more complete implementation, this would contain
    // game initialization logic such as resetting the board
    // and starting the main game loop
}

void Game::end_game() {
    std::cout << "Ending Tic Tac Toe game..." << std::endl;
    // In a more complete implementation, this would contain
    // cleanup logic and possibly display final results
}