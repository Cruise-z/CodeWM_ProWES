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
#include <cstdint>

Rules::Rules() = default;

Rules::~Rules() = default;

uint8_t Rules::check_win(const std::vector<uint8_t>& board) const {
    // Check if player 1 is the winner
    if (is_winner(board, 1)) {
        return 1;
    }
    
    // Check if player 2 is the winner
    if (is_winner(board, 2)) {
        return 2;
    }
    
    // No winner
    return 0;
}

bool Rules::is_winner(const std::vector<uint8_t>& board, uint8_t player) const {
    // Check horizontal lines
    if (check_horizontal(board, player)) {
        return true;
    }
    
    // Check vertical lines
    if (check_vertical(board, player)) {
        return true;
    }
    
    // Check diagonal lines
    if (check_diagonal(board, player)) {
        return true;
    }
    
    return false;
}

bool Rules::check_horizontal(const std::vector<uint8_t>& board, uint8_t player) const {
    // Check rows
    for (int row = 0; row < 3; ++row) {
        if (board[row * 3] == player && 
            board[row * 3 + 1] == player && 
            board[row * 3 + 2] == player) {
            return true;
        }
    }
    return false;
}

bool Rules::check_vertical(const std::vector<uint8_t>& board, uint8_t player) const {
    // Check columns
    for (int col = 0; col < 3; ++col) {
        if (board[col] == player && 
            board[col + 3] == player && 
            board[col + 6] == player) {
            return true;
        }
    }
    return false;
}

bool Rules::check_diagonal(const std::vector<uint8_t>& board, uint8_t player) const {
    // Check main diagonal (top-left to bottom-right)
    if (board[0] == player && board[4] == player && board[8] == player) {
        return true;
    }
    
    // Check anti-diagonal (top-right to bottom-left)
    if (board[2] == player && board[4] == player && board[6] == player) {
        return true;
    }
    
    return false;
}