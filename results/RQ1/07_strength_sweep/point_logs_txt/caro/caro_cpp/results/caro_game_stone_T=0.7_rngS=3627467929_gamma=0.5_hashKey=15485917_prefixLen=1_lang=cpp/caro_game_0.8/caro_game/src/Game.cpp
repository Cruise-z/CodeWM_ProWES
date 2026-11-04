#include "Game.h"
#include <iostream>

Game::Game() : board(9, 0) {}

Game::~Game() = default;

void Game::start_game() {
    std::cout << "Game started!\n";
}

void Game::end_game() {
    std::cout << "Game ended!\n";
}

void Game::play_turn(int position, int player_id) {
    if (position >= 0 && position < 9 && board[position] == 0) {
        board[position] = player_id;
    }
}

bool Game::check_game_end() {
    return rules.check_win(board, 1) || rules.check_win(board, 2);
}