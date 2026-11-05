#include "Game.h"
#include <iostream>

Game::Game() : board(3, std::vector<int>(3, 0)) {}

void Game::start_game() {
    std::cout << "Game started!" << std::endl;
}

void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
}

void Game::play_turn(int position, int player_id) {
    // Convert position to row and column (assuming positions 0-8)
    int row = position / 3;
    int col = position % 3;
    
    // Place the mark if the position is valid and empty
    if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == 0) {
        board[row][col] = player_id;
    }
}

bool Game::is_game_over() const {
    // Check for win or draw
    return rules.check_win(board, 1) || rules.check_win(board, 2) || 
           !board.empty() && board[0][0] != 0 && board[0][1] != 0 && board[0][2] != 0 &&
           board[1][0] != 0 && board[1][1] != 0 && board[1][2] != 0 &&
           board[2][0] != 0 && board[2][1] != 0 && board[2][2] != 0;
}

int Game::get_winner() const {
    // Check if player 1 wins
    if (rules.check_win(board, 1)) {
        return 1;
    }
    // Check if player 2 wins
    else if (rules.check_win(board, 2)) {
        return 2;
    }
    // No winner
    else {
        return 0;
    }
}