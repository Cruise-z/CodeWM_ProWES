#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <iostream>

Game::Game() 
    : player1_(std::make_unique<Player>()) 
    , player2_(std::make_unique<Player>()) 
    , rules_(std::make_unique<Rules>()) {
}

void Game::start_game() {
    std::cout << "Starting Tic Tac Toe game...\n";
    // In a real implementation, this might initialize the game state,
    // display the board, or handle player turns
}

void Game::end_game() {
    std::cout << "Ending Tic Tac Toe game.\n";
    // In a real implementation, this might clean up resources,
    // display final scores, or save game state
}