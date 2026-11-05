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

// Forward declaration of Board to avoid circular dependency
class Board;

class Rules {
 public:
  // Check if there is a winner on the board
  // Returns true if there is a winning condition, false otherwise
  bool check_win(const Board& board);

  // Check if the game is a draw (board full with no winner)
  // Returns true if the game is a draw, false otherwise
  bool check_draw(const Board& board);
};

#endif  // INCLUDE_RULES_H_