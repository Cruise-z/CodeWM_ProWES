"""Pure rules implementation for Caro game winning conditions.

Provides a single, pure function for determining if a given move
creates five or more stones in a sequence in any of the principal
directions: horizontal, vertical, diagonal down-right, and diagonal up-right.
"""

from typing import List, Optional, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a sequence of 5+ consecutive stones.

    This function examines the board in exactly four primary directions:
        - Horizontal (0, 1)
        - Vertical (1, 0)
        - Diagonal Down-Right (1, 1)
        - Diagonal Up-Right (-1, 1)

    Args:
        board: Board instance containing current state
        row: Row index (0-based from top) to check
        col: Column index (0-based from left) to check
        player: Player whose stones we're counting for potential winning lines.

    Returns:
        True if a sequence of 5 or more stones exists in one of the directions,
            including the newly placed stone. False otherwise.

    Precondition:
        Player must have been placed into board cell (row, col) prior to calling.
        Cell (row, col) must contain player.
    """

    def _count_direction(dr: int, dc: int) -> int:
        """
        Count consecutive stones in one of the 4 primary diagonal/directional lines.

        Args:
           dr: Direction row delta (-1, 0, or 1)
           dc: Direction column delta (-1, 0, or 1)

        Excludes current stone at (r,c) from count since it's already accounted for.
        """
        counter = 0
        r, c = row + dr, col + dc
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            counter += 1
            r += dr
            c += dc
        
        return counter


    def _count_total_horizontal() -> int:
        return 1 + \
                _count_direction( 0,  1) + \
                _count_direction( 0, -1)

    def _count_total_vertical() -> int:
        return 1 + \
                _count_direction( 1,  0) + \
                _count_direction(-1,  0)

    def _count_total_drdiag() -> int:
        return 1 + \
                _count_direction( 1,  1) + \
                _count_direction(-1, -1)

    def _count_total_urdiag() -> int:
        return 1 + \
                _count_direction(-1,  1) + \
                _count_direction( 1, -1)

    counts = [
        _count_total_horizontal(), 
        _count_total_vertical(), 
        _count_total_drdiag(), 
        _count_total_urdiag(),
     ]
    return any(c >= 5 for c in counts)