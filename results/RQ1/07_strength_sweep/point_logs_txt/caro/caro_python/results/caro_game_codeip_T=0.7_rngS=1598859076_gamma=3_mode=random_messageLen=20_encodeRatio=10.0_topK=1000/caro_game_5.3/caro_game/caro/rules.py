"""Pure win detection rules for the Caro game."""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function checks all four principal directions: horizontal, vertical,
    diagonal down-right, and diagonal up-right. The check is inclusive of
    the newly placed stone.

    Args:
        board: The board instance to check.
        row: The row index where the player just placed a stone.
        col: The column index where the player just placed a stone.
        player: The player who just placed the stone.

    Returns:
        True if there are 5 or more consecutive stones of player in any of
        the four directions; False otherwise.

    Note:
        This function assumes the placement at (row, col) is valid and
        that the cell is occupied by player after the move.
        It only checks for lines of length 5 or more and does not
        consider longer lines specially (they count as a win too).
    """
    # Direction vectors: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Start count at 1 because the new stone itself counts
        
        # Check in positive direction
        r, c = row + delta_row, col + delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r += delta_row
            c += delta_col
        
        # Check in negative direction
        r, c = row - delta_row, col - delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r -= delta_row
            c -= delta_col
        
        # If we have 5 or more stones in a line, player wins
        if count >= 5:
            return True
    
    return False