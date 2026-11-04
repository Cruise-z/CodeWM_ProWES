/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Rules.h"
#include <vector>

/**
 * @brief Constructs a new Rules object.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {}

/**
 * @brief Checks if the specified player has won the game.
 * 
 * Evaluates the current board state to determine if the given player has
 * achieved a winning condition (three in a row, column, or diagonal).
 * 
 * @param board The current state of the game board (size 9, values 0=empty, 1=player1, 2=player2)
 * @param player The player number (1 or 2) to check for a win
 * @return true if the specified player has won, false otherwise
 */
bool Rules::check_win(const std::vector<int>& board, int player) const {
    // Define all possible winning lines (rows, columns, diagonals)
    const std::vector<std::vector<int>> winning_lines = {
        {0, 1, 2},  // Top row
        {3, 4, 5},  // Middle row
        {6, 7, 8},  // Bottom row
        {0, 3, 6},  // Left column
        {1, 4, 7},  // Middle column
        {2, 5, 8},  // Right column
        {0, 4, 8},  // Diagonal top-left to bottom-right
        {2, 4, 6}   // Diagonal top-right to bottom-left
    };
    
    // Check each winning line
    for (const auto& line : winning_lines) {
        if (IsWinningLine(board, line, player)) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if a specific line (row, column, or diagonal) contains a win for the player.
 * 
 * @param board The current state of the game board
 * @param line_indices Indices of cells that form the line to check
 * @param player The player number to check for a win
 * @return true if the player has won on this line, false otherwise
 */
bool Rules::IsWinningLine(const std::vector<int>& board, 
                          const std::vector<int>& line_indices, 
                          int player) const {
    // Check if all cells in the line belong to the specified player
    for (int index : line_indices) {
        if (board[index] != player) {
            return false;
        }
    }
    
    return true;
}