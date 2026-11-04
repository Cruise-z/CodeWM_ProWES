"""Pure win detection rules for the Caro game."""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function checks all four principal directions from the new stone:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The board object.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player who just placed the stone.

    Returns:
        True if there are 5 or more stones connected in any of the four directions,
        False otherwise.

    Note:
        This function assumes the move is valid (cell is occupied by player)
        but does not validate the placement itself (bounds, emptiness).
        It only looks for lines of at least length 5.
        It's the caller's responsibility to verify board boundaries and cell occupancy.
    """
    # Direction vectors: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Start count at 1 because the new stone itself counts
        
        # Check in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
        
        # Check in negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col
        
        # If we have 5 or more consecutive stones, we have a win
        if count >= 5:
            return True
    
    return False