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
#include <vector>

bool Rules::check_win(const std::array<int, 9>& board) const {
    auto winning_combinations = get_winning_combinations();
    for (const auto& combination : winning_combinations) {
        if (is_line_winner(board, combination)) {
            return true;
        }
    }
    return false;
}

bool Rules::check_draw(const std::array<int, 9>& board) const {
    // Check if there are any empty positions left
    auto empty_positions = std::count(board.begin(), board.end(), 0);
    if (empty_positions > 0) {
        return false;
    }
    
    // If no empty positions, check if there's a winner
    return !check_win(board);
}

std::vector<std::vector<int>> Rules::get_winning_combinations() {
    return {
        {0, 1, 2},  // Top row
        {3, 4, 5},  // Middle row
        {6, 7, 8},  // Bottom row
        {0, 3, 6},  // Left column
        {1, 4, 7},  // Middle column
        {2, 5, 8},  // Right column
        {0, 4, 8},  // Diagonal from top-left to bottom-right
        {2, 4, 6}   // Diagonal from top-right to bottom-left
    };
}

bool Rules::is_line_winner(const std::array<int, 9>& board, 
                           const std::vector<int>& line) const {
    int first_value = board[line[0]];
    if (first_value == 0) {
        return false;  // Empty position means no winner yet
    }
    
    // Check if all positions in the line have the same value
    return std::all_of(line.begin(), line.end(), 
                       [&board, first_value](int index) {
                           return board[index] == first_value;
                       });
}