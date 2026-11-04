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
#include <cstring>

Rules::Rules() : game_state_(0) {
    // Initialize the board to all empty positions (0)
    std::memset(board_, 0, sizeof(board_));
}

Rules::~Rules() = default;

bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board_[i] != 0 && board_[i] == board_[i+1] && board_[i] == board_[i+2]) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; ++i) {
        if (board_[i] != 0 && board_[i] == board_[i+3] && board_[i] == board_[i+6]) {
            return true;
        }
    }
    
    // Check diagonals
    if (board_[0] != 0 && board_[0] == board_[4] && board_[0] == board_[8]) {
        return true;
    }
    if (board_[2] != 0 && board_[2] == board_[4] && board_[2] == board_[6]) {
        return true;
    }
    
    return false;
}

bool Rules::check_draw() const {
    // Check if all positions are filled and no winner
    for (int i = 0; i < 9; ++i) {
        if (board_[i] == 0) {
            return false; // There's an empty position
        }
    }
    return !check_win(); // Draw if board is full and no winner
}

int Rules::get_game_state() const {
    return game_state_;
}

void Rules::reset_game() {
    std::memset(board_, 0, sizeof(board_));
    game_state_ = 0;
}

void Rules::set_game_state(int state) {
    game_state_ = state;
}

bool Rules::place_mark(int player, int position) {
    // Validate player (should be 1 or 2)
    if (player != 1 && player != 2) {
        return false;
    }
    
    // Validate position
    if (!is_valid_position(position)) {
        return false;
    }
    
    // Check if position is occupied
    if (is_position_occupied(position)) {
        return false;
    }
    
    // Place the mark
    board_[position - 1] = player;
    
    // Update game state if there's a winner
    if (check_win()) {
        game_state_ = player;
    } else if (check_draw()) {
        game_state_ = -1; // Draw
    } else {
        game_state_ = 0; // Ongoing
    }
    
    return true;
}

bool Rules::is_valid_position(int position) const {
    return position >= 1 && position <= 9;
}

bool Rules::is_position_occupied(int position) const {
    if (!is_valid_position(position)) {
        return false;
    }
    return board_[position - 1] != 0;
}