#include "Rules.h"
#include <algorithm>
#include <vector>

bool Rules::check_win(const std::vector<int>& player1_marks, const std::vector<int>& player2_marks) const {
    // Define winning combinations for a 3x3 Tic Tac Toe board
    // Each combination represents three positions in a line (row, column, diagonal)
    const std::vector<std::vector<int>> winning_combinations = {
        {0, 1, 2},  // Top row
        {3, 4, 5},  // Middle row
        {6, 7, 8},  // Bottom row
        {0, 3, 6},  // Left column
        {1, 4, 7},  // Middle column
        {2, 5, 8},  // Right column
        {0, 4, 8},  // Diagonal from top-left to bottom-right
        {2, 4, 6}   // Diagonal from top-right to bottom-left
    };

    // Check if any of the winning combinations are fully marked by player1
    for (const auto& combination : winning_combinations) {
        bool is_winner = true;
        for (int position : combination) {
            if (std::find(player1_marks.begin(), player1_marks.end(), position) == player1_marks.end()) {
                is_winner = false;
                break;
            }
        }
        if (is_winner) {
            return true;
        }
    }

    // Check if any of the winning combinations are fully marked by player2
    for (const auto& combination : winning_combinations) {
        bool is_winner = true;
        for (int position : combination) {
            if (std::find(player2_marks.begin(), player2_marks.end(), position) == player2_marks.end()) {
                is_winner = false;
                break;
            }
        }
        if (is_winner) {
            return true;
        }
    }

    // No winner found
    return false;
}

bool Rules::check_draw(const std::vector<int>& player1_marks, const std::vector<int>& player2_marks) const {
    // Total possible positions on a 3x3 board
    const int total_positions = 9;
    
    // Calculate total number of marks placed by both players
    int total_marks = player1_marks.size() + player2_marks.size();
    
    // A draw occurs when all positions are filled and there's no winner
    return (total_marks == total_positions) && !check_win(player1_marks, player2_marks);
}