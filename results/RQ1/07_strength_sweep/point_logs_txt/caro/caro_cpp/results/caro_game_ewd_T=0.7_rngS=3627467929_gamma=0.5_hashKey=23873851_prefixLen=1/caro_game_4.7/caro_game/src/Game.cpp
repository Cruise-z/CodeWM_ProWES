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
    std::cout << "Game started!" << std::endl;
    // In a full implementation, this might involve initializing the board
    // and setting up the game state
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    // In a full implementation, this might involve cleaning up resources
    // and determining the final game result
}