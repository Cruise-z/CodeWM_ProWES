#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <iostream>

Game::Game() 
    : player1_(std::make_unique<Player>()),
      player2_(std::make_unique<Player>()),
      rules_(std::make_unique<Rules>()) {}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // In a more complete implementation, this would initialize the game state,
    // handle player turns, and manage the game loop
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
    // In a more complete implementation, this would clean up resources
    // and potentially display final game results
}