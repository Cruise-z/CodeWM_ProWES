#include "Player.h"
#include <vector>

class Player {
private:
    std::vector<int> marks;  // Store positions where player has placed marks

public:
    // Place a mark at the specified position
    void place_mark(int position) {
        marks.push_back(position);
    }
    
    // Get all marks placed by this player
    const std::vector<int>& get_marks() const {
        return marks;
    }
};