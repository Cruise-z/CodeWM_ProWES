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

#ifndef INCLUDE_PLAYER_H_
#define INCLUDE_PLAYER_H_

class Player {
 public:
  // Constructor initializes a player
  Player();

  // Destructor
  ~Player();

  // Place a mark at the specified position
  // @param position: the position where the mark should be placed
  void place_mark(int position);
  
 private:
  // Internal representation of the player's marks
  // For simplicity, we'll store marks in a fixed-size array
  // In a real implementation, this might be more complex
  static const int kBoardSize = 9;
  bool marks_[kBoardSize];
};

#endif  // INCLUDE_PLAYER_H_