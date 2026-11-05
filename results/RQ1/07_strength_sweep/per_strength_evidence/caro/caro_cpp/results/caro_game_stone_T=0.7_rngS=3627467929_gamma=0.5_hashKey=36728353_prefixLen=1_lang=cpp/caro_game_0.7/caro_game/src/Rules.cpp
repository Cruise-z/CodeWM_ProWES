#include "Rules.h"

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win() const {
    // Check rows
    if (check_line(0, 1, 2)) return true;
    if (check_line(3, 4, 5)) return true;
    if (check_line(6, 7, 8)) return true;
    
    // Check columns
    if (check_line(0, 3, 6)) return true;
    if (check_line(1, 4, 7)) return true;
    if (check_line(2, 5, 8)) return true;
    
    // Check diagonals
    if (check_line(0, 4, 8)) return true;
    if (check_line(2, 4, 6)) return true;
    
    return false;
}

bool Rules::check_line(int a, int b, int c) const {
    // Check if all three positions are the same and not empty
    if (board_[a] != 0 && board_[a] == board_[b] && board_[a] == board_[c]) {
        return true;
    }
    return false;
}