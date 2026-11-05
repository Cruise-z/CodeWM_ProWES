"""Pure rules for detecting wins in the Caro game."""

from typing import Protocol

from .board import Board
from .types import Player


class _BoardLike(Protocol):
    """Protocol for board-like objects used in win detection."""

    def in_bounds(self, row: int, col: int) -> bool: ...
    
    def get_cell(self, row: int, col: int) -> Player | None: ...


def has_five_or_more(
    board: _BoardLike,
    row: int,
    col: int,
    player: Player,
) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines the four principal directions (horizontal,
    vertical, diagonal down-right, diagonal up-right) from the specified
    position to count how many consecutive stones belonging to the player
    exist, including the newly placed one.

    Args:
        board: An object implementing the _BoardLike protocol.
        row: The row index of the most recently placed stone.
        col: The column index of the most recently placed stone.
        player: The player whose stone was placed.

    Returns:
        True if there are 5 or more stones in a line (including the new one),
        False otherwise.
    """
    # Directions: (row_delta, col_delta)
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]
    
    for dr, dc in directions:
        count = 1  # Count the new stone
        
        # Count in the positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        if count >= 5:
            return True
            
    return False