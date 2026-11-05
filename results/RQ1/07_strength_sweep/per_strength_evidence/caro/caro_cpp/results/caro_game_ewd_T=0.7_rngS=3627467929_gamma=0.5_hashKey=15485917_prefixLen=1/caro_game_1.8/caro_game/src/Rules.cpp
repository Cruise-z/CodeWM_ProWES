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

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win(const int board[9], int player_id) const {
    // Define winning combinations: rows, columns, and diagonals
    const int winning_combinations[8][3] = {
        {0, 1, 2},  // Top row
        {3, 4, 5},  // Middle row
        {6, 7, 8},  // Bottom row
        {0, 3, 6},  // Left column
        {1, 4, 7},  // Middle column
        {2, 5, 8},  // Right column
        {0, 4, 8},  // Diagonal top-left to bottom-right
        {2, 4, 6}   // Diagonal top-right to bottom-left
    };

    // Check each winning combination
    for (const auto& combo : winning_combinations) {
        if (board[combo[0]] == player_id && 
            board[combo[1]] == player_id && 
            board[combo[2]] == player_id) {
            return true;
        }
    }

    return false;
}