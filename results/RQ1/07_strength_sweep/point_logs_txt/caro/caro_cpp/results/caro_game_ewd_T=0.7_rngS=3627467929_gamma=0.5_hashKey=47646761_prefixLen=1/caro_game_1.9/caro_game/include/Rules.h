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

#ifndef INCLUDE_RULES_H_
#define INCLUDE_RULES_H_

class Rules {
 public:
  // Default constructor
  Rules();

  // Destructor
  ~Rules();

  // Check if there is a winner
  // @return true if there is a winning condition, false otherwise
  bool check_win() const;
  
 private:
  // Internal representation of the game board
  // Using a simple array to represent a 3x3 board, where:
  // 0 = empty cell, 1 = player1's mark, 2 = player2's mark
  static const int kBoardSize = 9;
  int board_[kBoardSize];
};

#endif  // INCLUDE_RULES_H_