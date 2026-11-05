#ifndef PLAYER_H
#define PLAYER_H

#include <vector>

class Player {
private:
    std::vector<int> marks;

public:
    // Place a mark at the specified position
    void place_mark(int position);
    
    // Get the marks placed by this player
    const std::vector<int>& get_marks() const;
};

#endif // PLAYER_H