#ifndef PLAYER_H
#define PLAYER_H

// Forward declaration to avoid unnecessary includes
class Player {
public:
    Player() = default;
    virtual ~Player() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Player(const Player&) = delete;
    Player& operator=(const Player&) = delete;
    
    /**
     * Place a mark at the specified position
     * @param position The position where the mark should be placed (0-8 for a 3x3 board)
     * @return true if the mark was successfully placed, false otherwise
     */
    virtual bool place_mark(int position) = 0;
};

#endif // PLAYER_H