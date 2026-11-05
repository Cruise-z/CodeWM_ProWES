#include "Rules.h"
#include <algorithm>

const std::vector<std::vector<int>> Rules::WINNING_COMBINATIONS = {
    {0, 1, 2},  // top row
    {3, 4, 5},  // middle row
    {6, 7, 8},  // bottom row
    {0, 3, 6},  // left column
    {1, 4, 7},  // center column
    {2, 5, 8},  // right column
    {0, 4, 8},  // diagonal
    {2, 4, 6}   // anti-diagonal
};

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win(const std::array<int, 9>& board) const {
    return check_player_win(board, 1) || check_player_win(board, 2);
}

bool Rules::check_draw(const std::array<int, 9>& board) const {
    // Check if board is full (no empty spaces)
    auto is_full = std::all_of(board.begin(), board.end(), 
                               [](int pos) { return pos != 0; });
    
    // Check if there's no winner
    bool no_winner = !check_win(board);
    
    return is_full && no_winner;
}

int Rules::get_winner(const std::array<int, 9>& board) const {
    if (check_player_win(board, 1)) {
        return 1;
    } else if (check_player_win(board, 2)) {
        return 2;
    }
    return 0;
}

bool Rules::check_player_win(const std::array<int, 9>& board, int player) const {
    // Check each winning combination
    for (const auto& combination : WINNING_COMBINATIONS) {
        bool all_match = true;
        for (int pos : combination) {
            if (board[pos] != player) {
                all_match = false;
                break;
            }
        }
        if (all_match) {
            return true;
        }
    }
    return false;
}