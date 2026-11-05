"""Pure win detection rules for the Caro game."""

from typing import Protocol
from .board import Board
from .types import Player


class BoardProtocol(Protocol):
    """Protocol for Board-like objects."""
    def in_bounds(self, row: int, col: int) -> bool: ...
    def get_cell(self, row: int, col: int) -> Player | None: ...


def has_five_or_more(board: BoardProtocol, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    Checks all four principal directions:
    - Horizontal (0, 1)
    - Vertical (1, 0)
    - Diagonal down-right (1, 1)
    - Diagonal up-right (-1, 1)

    Args:
        board: The board to check.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player who placed the new stone.

    Returns:
        True if there are five or more consecutive stones (including the new one)
        in any of the four directions; False otherwise.
    """
    # Direction vectors: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the new stone itself
        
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
        
        if count >= 5:
            return True
    
    return False