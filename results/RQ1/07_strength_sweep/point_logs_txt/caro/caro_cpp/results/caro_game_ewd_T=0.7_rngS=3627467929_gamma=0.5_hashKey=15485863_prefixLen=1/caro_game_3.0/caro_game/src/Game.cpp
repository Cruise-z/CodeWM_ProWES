#include "Game.h"
#include <iostream>

Game::Game() 
    : player1_(std::make_unique<Player>(1)),
      player2_(std::make_unique<Player>(2)),
      rules_(std::make_unique<Rules>()) {}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Starting Tic Tac Toe game..." << std::endl;
    // In a more complete implementation, this would contain
    // game loop logic and interaction between players and rules
}

void Game::end_game() {
    std::cout << "Ending Tic Tac Toe game..." << std::endl;
}