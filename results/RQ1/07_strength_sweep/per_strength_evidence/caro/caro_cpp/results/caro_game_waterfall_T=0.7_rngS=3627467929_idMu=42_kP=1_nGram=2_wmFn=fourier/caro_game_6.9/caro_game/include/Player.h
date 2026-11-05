#ifndef PLAYER_H
#define PLAYER_H

#include <vector>

class Player {
public:
    Player() = default;
    ~Player() = default;
    
    /**
     * Place a mark on the board at the specified position
     * @param position The position (0-8) where the mark should be placed
     * @param board The current game board represented as a vector of integers
     * @return True if the move was valid and successful, false otherwise
     */
    bool place_mark(int position, std::vector<int>& board) const;
};

#endif // PLAYER_H