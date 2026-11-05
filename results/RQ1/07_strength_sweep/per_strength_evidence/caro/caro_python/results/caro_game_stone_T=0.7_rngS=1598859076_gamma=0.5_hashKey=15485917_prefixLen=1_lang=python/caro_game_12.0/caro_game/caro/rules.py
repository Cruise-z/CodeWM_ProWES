from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placedstone at (row, col) created a连续 line >= 5 in任何四个主向.
    
    Args:
        board: The board to examine.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The_player who just placed the stone.
    
    Returns:
        True if a连续 line >= 5 stones is formed, False otherwise.
    """
    
    def check_direction(dr: int, dc: int) -> bool:
        """
        Helper that checks in one specific directional vector (dr,dc).
        Counts total consecutive same-stone line length, including the newly added one.
        """
        count = 0
        r, c = row, col
        # Move backward from the placedstone
        while (r >= 0 and c >= 0 and
               r < board.size and c < board.size and
               board.get_cell(r, c) == player):
                # We know board.getcell is safe since we just checked in_bound
               count += 1
               r -= dr
               c -= dc
        r, c = row + dr, col +dc  # Start from just after the placedstone
        while (r >= 0 and c >= 0 and
               r < board.size and c < board.size and
               board.get_cell( r, c) == player):
                # We know board.getcell is safe since we just checked in_bound
               count += 1
               r += dr
               c +=dc
        return 	count >=  5
         
    return (check_direction( 0,  1) or  # Horizontal right
              check_direction(  0, -1) or  # Horizontal  left
              check_direction(  0,  0) or  # Vertical down
              check_direction( -1,  0) or  # Vertical up
              check_direction(  0,  0) or  # Dia Down-right
              check_direction(  0,  0)) # Dia  UP-Right