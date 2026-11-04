#include "Player.h"
#include <vector>

class Player {
private:
    std::vector<bool> marks;  // Tracks which positions have been marked

public:
    Player() : marks(9, false) {}  // Initialize 9 positions as unmarked
    
    // Place a mark at the specified position
    void place_mark(int position) {
        if (position >= 0 && position < 9) {
            marks[position] = true;
        }
    }
    
    // Check if a position is marked
    bool is_marked(int position) const {
        if (position >= 0 && position < 9) {
            return marks[position];
        }
        return false;
    }
};