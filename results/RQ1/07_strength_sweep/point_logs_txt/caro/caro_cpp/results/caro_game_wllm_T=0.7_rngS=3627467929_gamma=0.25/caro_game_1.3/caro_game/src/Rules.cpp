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
#include <algorithm>

Rules::Rules() : board_state_(0), current_player_(1) {
  // Initialize the board state to 0 (empty board)
  // Player 1 is represented by 1, Player 2 by 2
  // Board positions are numbered 0-8
}

Rules::~Rules() = default;

bool Rules::check_win() const {
  // Check all possible winning combinations
  // Rows
  if ((board_state_ & 0x007) == 0x007 ||  // Top row
      (board_state_ & 0x038) == 0x038 ||  // Middle row
      (board_state_ & 0x1C0) == 0x1C0) {  // Bottom row
    return true;
  }
  
  // Columns
  if ((board_state_ & 0x049) == 0x049 ||  // Left column
      (board_state_ & 0x092) == 0x092 ||  // Middle column
      (board_state_ & 0x124) == 0x124) {  // Right column
    return true;
  }
  
  // Diagonals
  if ((board_state_ & 0x124) == 0x124 ||  // Anti-diagonal
      (board_state_ & 0x054) == 0x054) {  // Main diagonal
    return true;
  }
  
  return false;
}

bool Rules::check_draw() const {
  // A draw occurs when all positions are filled and no one has won
  // Board is full when all 9 positions have been played
  // Each position is represented by 2 bits (00 = empty, 01 = player1, 10 = player2)
  // So 9 positions = 18 bits total
  // We need to check if all bits are set to non-zero values
  // But since we're using a simple bit mask approach, we just check if all positions are filled
  
  // Count how many positions are filled (not zero)
  int filled_positions = 0;
  for (int i = 0; i < 9; ++i) {
    int pos_value = (board_state_ >> (2*i)) & 0x003;
    if (pos_value != 0) {
      filled_positions++;
    }
  }
  
  // If all 9 positions are filled, it's a draw (no winner)
  return filled_positions == 9 && !check_win();
}

bool Rules::is_valid_move(int position) const {
  // Valid move must be within range [0, 8]
  if (position < 0 || position > 8) {
    return false;
  }
  
  // Position must not already be occupied
  return !is_position_occupied(position);
}

int Rules::get_board_state() const {
  return board_state_;
}

void Rules::set_board_state(int board_state) {
  board_state_ = board_state;
}

void Rules::reset_board() {
  board_state_ = 0;
  current_player_ = 1;
}

int Rules::get_current_player() const {
  return current_player_;
}

void Rules::set_current_player(int player) {
  if (player == 1 || player == 2) {
    current_player_ = player;
  }
}

bool Rules::make_move(int position, int player) {
  // Validate inputs
  if (position < 0 || position > 8) {
    return false;
  }
  
  if (player != 1 && player != 2) {
    return false;
  }
  
  // Check if position is already occupied
  if (is_position_occupied(position)) {
    return false;
  }
  
  // Calculate bit shift for the position
  int shift = 2 * position;
  
  // Set the player at the specified position
  // Player 1 = 01, Player 2 = 10
  board_state_ |= (player << shift);
  
  return true;
}

bool Rules::is_position_occupied(int position) const {
  // Check if a position is already occupied
  // Position 0 = bits 0-1, Position 1 = bits 2-3, etc.
  int shift = 2 * position;
  int pos_value = (board_state_ >> shift) & 0x003;
  
  return pos_value != 0;
}