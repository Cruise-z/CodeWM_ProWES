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

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win() const {
  // Define winning combinations for a 3x3 Tic-Tac-Toe board
  // Each combination represents three positions in a line (row, column, diagonal)
  static const std::vector<std::vector<int>> winning_combinations = {
      {0, 1, 2},  // Top row
      {3, 4, 5},  // Middle row
      {6, 7, 8},  // Bottom row
      {0, 3, 6},  // Left column
      {1, 4, 7},  // Middle column
      {2, 5, 8},  // Right column
      {0, 4, 8},  // Diagonal from top-left to bottom-right
      {2, 4, 6}   // Diagonal from top-right to bottom-left
  };

  // Check each winning combination
  for (const auto& combo : winning_combinations) {
    // Get the player IDs for the three positions in this combination
    int player1 = -1;
    int player2 = -1;
    
    for (int pos : combo) {
      // Find the move at this position
      auto it = std::find_if(board_state_.begin(), board_state_.end(),
                            [pos](const std::pair<int, int>& p) {
                              return p.first == pos;
                            });
      
      if (it != board_state_.end()) {
        int player_id = it->second;
        if (player_id == 1) {
          player1 = 1;
        } else if (player_id == 2) {
          player2 = 2;
        }
      }
    }
    
    // If all three positions in this combination belong to the same player,
    // then that player has won
    if (player1 == 1 && player1 == player2) {
      return true;  // Player 1 wins
    } else if (player2 == 2 && player1 == player2) {
      return true;  // Player 2 wins
    }
  }
  
  return false;  // No winner
}

void Rules::place_mark(int position, int player_id) {
  // Validate input parameters
  if (position < 0 || position >= kMaxPositions) {
    return;  // Invalid position
  }
  
  if (player_id != 1 && player_id != 2) {
    return;  // Invalid player ID
  }
  
  // Check if position is already occupied
  auto it = std::find_if(board_state_.begin(), board_state_.end(),
                        [position](const std::pair<int, int>& p) {
                          return p.first == position;
                        });
  
  if (it != board_state_.end()) {
    return;  // Position already occupied
  }
  
  // Place the mark
  board_state_.emplace_back(position, player_id);
}

const std::vector<std::pair<int, int>>& Rules::get_board_state() const {
  return board_state_;
}