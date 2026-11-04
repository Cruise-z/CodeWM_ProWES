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
#include <algorithm>
#include <array>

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
 * @param board The current state of the game board (size 9, values 0=empty, 1=player1, 2=player2)
 * @return bool True if a player has won, false otherwise
 */
bool Rules::check_win(const std::vector<int>& board) const {
    // Define all possible winning combinations in a 3x3 grid
    // Each combination is a set of three indices that form a line
    static const std::array<std::array<int, 3>, 8> kWinningLines = {{
        {{0, 1, 2}},  // Top row
        {{3, 4, 5}},  // Middle row
        {{6, 7, 8}},  // Bottom row
        {{0, 3, 6}},  // Left column
        {{1, 4, 7}},  // Middle column
        {{2, 5, 8}},  // Right column
        {{0, 4, 8}},  // Diagonal top-left to bottom-right
        {{2, 4, 6}}   // Diagonal top-right to bottom-left
    }};
    
    // Check each winning line
    for (const auto& line : kWinningLines) {
        // Get the values at the three positions in the line
        int first_value = board[line[0]];
        int second_value = board[line[1]];
        int third_value = board[line[2]];
        
        // If all three positions have the same non-zero value, we have a winner
        if (first_value != 0 && first_value == second_value && second_value == third_value) {
            return true;
        }
    }
    
    // No winning line found
    return false;
}