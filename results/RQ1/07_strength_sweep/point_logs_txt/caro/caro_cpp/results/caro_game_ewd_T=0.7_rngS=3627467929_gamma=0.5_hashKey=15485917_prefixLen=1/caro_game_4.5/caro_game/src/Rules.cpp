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
 * @brief Checks if there is a winner on the board.
 * 
 * Evaluates the current board state to determine if any player has won
 * by getting three of their marks in a row (horizontally, vertically, or diagonally).
 * 
 * @param board The current state of the game board (size 9), where:
 *              0 = empty cell, 1 = player 1's mark, 2 = player 2's mark
 * @return bool True if a player has won, false otherwise
 */
bool Rules::check_win(const std::vector<int>& board) const {
    // Define all possible winning combinations
    // Rows
    const std::vector<std::vector<int>> winning_combinations = {
        {0, 1, 2}, // Top row
        {3, 4, 5}, // Middle row
        {6, 7, 8}, // Bottom row
        {0, 3, 6}, // Left column
        {1, 4, 7}, // Middle column
        {2, 5, 8}, // Right column
        {0, 4, 8}, // Diagonal from top-left to bottom-right
        {2, 4, 6}  // Diagonal from top-right to bottom-left
    };

    // Check each winning combination
    for (const auto& combination : winning_combinations) {
        int first = board[combination[0]];
        // Skip if first element is empty
        if (first == 0) {
            continue;
        }
        // Check if all elements in this combination are the same
        bool is_winning = true;
        for (size_t i = 1; i < combination.size(); ++i) {
            if (board[combination[i]] != first) {
                is_winning = false;
                break;
            }
        }
        if (is_winning) {
            return true;
        }
    }
    
    return false;
}