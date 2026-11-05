#include "Player.h"
#include <vector>

// Static member to track all placed marks
static std::vector<int> placed_marks;

void Player::place_mark(int position) {
    // Validate position range
    if (position < 0 || position > 8) {
        return;
    }
    
    // Mark the position as placed
    placed_marks.push_back(position);
}