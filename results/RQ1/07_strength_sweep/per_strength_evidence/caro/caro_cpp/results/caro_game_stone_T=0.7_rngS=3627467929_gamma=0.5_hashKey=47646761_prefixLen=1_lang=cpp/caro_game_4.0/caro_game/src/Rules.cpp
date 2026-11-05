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
#include "Player.h"

Rules::Rules() : player1_(nullptr), player2_(nullptr) {}

Rules::~Rules() = default;

void Rules::set_players(const Player& player1, const Player& player2) {
  player1_ = &player1;
  player2_ = &player2;
}

bool Rules::check_win() const {
  if (!player1_ || !player2_) {
    return false;
  }
  
  return check_win_for_player(*player1_) || check_win_for_player(*player2_);
}

bool Rules::check_win_for_player(const Player& player) const {
  // Check all possible winning lines (rows, columns, diagonals)
  // Top row
  if (check_line(0, 1, 2, player)) return true;
  // Middle row
  if (check_line(3, 4, 5, player)) return true;
  // Bottom row
  if (check_line(6, 7, 8, player)) return true;
  // Left column
  if (check_line(0, 3, 6, player)) return true;
  // Middle column
  if (check_line(1, 4, 7, player)) return true;
  // Right column
  if (check_line(2, 5, 8, player)) return true;
  // Diagonal from top-left to bottom-right
  if (check_line(0, 4, 8, player)) return true;
  // Diagonal from top-right to bottom-left
  if (check_line(2, 4, 6, player)) return true;
  
  return false;
}

bool Rules::check_line(int pos1, int pos2, int pos3, const Player& player) {
  return player.has_mark_at(pos1) && 
         player.has_mark_at(pos2) && 
         player.has_mark_at(pos3);
}