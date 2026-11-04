"""Pure rules for the Caro game implementation."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at the given position creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal, vertical,
    and two diagonals) from the given position to see if placing a stone there
    results in a contiguous line of the player's stones that is 5 or more in length.

    Args:
        board: The game board to evaluate.
        row: The row index where the stone is to be placed.
        col: The column index where the stone is to be placed.
        player: The player who will place the stone.

    Returns:
        True if placing the stone at (row, col) results in a line of 5 or more stones,
        False otherwise.

    Note:
        - This function is purely functional and does not mutate the board state.
        - It assumes that the placement is valid (i.e. cell at (row, col) is empty).
        - Directions are checked in the order: horizontal, vertical, diagonal-down-right,
          and diagonal-up-right.
    """
    # Define the four principal directions: horizontal, vertical, diagonal-down-right, diagonal-up-right
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    )
    
    # Check each direction
    for dr, dc in directions:
        count = 1  # Start counting with the newly placed stone
        
        # Check in positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check in negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we have 5 or more stones in a line, return True
        if count >= 5:
            return True
    
    # No line of 5 or more found in any direction
    return False