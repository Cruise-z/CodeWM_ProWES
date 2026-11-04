#ifndef PLAYER_H
#define PLAYER_H

#include <vector>

class Player {
public:
    // Constructor
    Player();

    // Destructor
    ~Player();

    // Place a mark on the board at the specified position
    void place_mark(std::vector<int>& board, int position, int player_id);

private:
    // Private member variables can be added here if needed
};

#endif // PLAYER_H