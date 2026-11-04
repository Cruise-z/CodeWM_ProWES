#include "Player.h"
#include <vector>
#include <array>

Player::Player() = default;

Player::~Player() = default;

bool Player::place_mark(int row, int col, std::array<std::array<int, 3>, 3>& board) {
    // Validate input range
    if (row < 0 || row > 2 || col < 0 || col > 2) {
        return false;
    }
    
    // Check if cell is already occupied
    if (board[row][col] != 0) {
        return false;
    }
    
    // Place the player's mark on the board
    board[row][col] = 1; // Assuming player 1's mark is 1
    return true;
}