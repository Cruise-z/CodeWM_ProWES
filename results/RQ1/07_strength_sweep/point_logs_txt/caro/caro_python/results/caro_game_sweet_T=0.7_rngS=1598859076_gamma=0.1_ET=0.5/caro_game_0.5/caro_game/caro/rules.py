"""Pure rules implementation for Caro game win detection."""

from typing import Tuple

from caro.board import Board
from caro.types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal, vertical,
    diagonal down-right, diagonal up-right) from the newly placed stone to
    determine if a continuous line of 5 or more stones exists.

    Args:
        board: The game board instance.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player whose stone was placed.

    Returns:
        True if a line of 5 or more stones exists in any direction, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    )

    for dr, dc in directions:
        count = 1  # Count the newly placed stone
        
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
            
        if count >= 5:
            return True
            
    return False