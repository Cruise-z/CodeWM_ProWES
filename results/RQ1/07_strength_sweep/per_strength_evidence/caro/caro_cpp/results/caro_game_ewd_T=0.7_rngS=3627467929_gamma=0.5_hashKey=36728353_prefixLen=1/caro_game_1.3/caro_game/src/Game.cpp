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
    
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the basic flow
    player1_->place_mark(0);
    player2_->place_mark(1);
    
    if (rules_->check_win()) {
        std::cout << "We have a winner!" << std::endl;
    } else {
        std::cout << "No winner yet." << std::endl;
    }
}

void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game..." << std::endl;
}