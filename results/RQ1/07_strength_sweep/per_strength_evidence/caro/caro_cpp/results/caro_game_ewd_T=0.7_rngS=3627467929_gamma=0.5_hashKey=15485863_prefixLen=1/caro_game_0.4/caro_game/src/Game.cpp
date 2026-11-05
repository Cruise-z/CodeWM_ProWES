#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <iostream>

Game::Game() : board(9, 0) {
    // Initialize the board with zeros (empty positions)
}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    
    // Example game flow
    player1.place_mark(0);
    player2.place_mark(1);
    player1.place_mark(2);
    
    // Check for win after each move
    if (rules.check_win()) {
        std::cout << "We have a winner!" << std::endl;
    }
}

void Game::end_game() {
    std::cout << "Game ended." << std::endl;
}