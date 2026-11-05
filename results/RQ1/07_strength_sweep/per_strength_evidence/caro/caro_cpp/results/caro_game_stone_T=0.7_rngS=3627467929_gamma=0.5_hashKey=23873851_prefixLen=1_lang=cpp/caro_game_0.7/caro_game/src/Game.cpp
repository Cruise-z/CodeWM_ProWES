#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <iostream>

Game::Game() : player1_(new Player()), player2_(new Player()), rules_(new Rules()) {}

Game::~Game() {
    delete player1_;
    delete player2_;
    delete rules_;
}

void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // Game initialization logic would go here
    // For now, we just print a message
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game..." << std::endl;
    // Game cleanup logic would go here
    // For now, we just print a message
}