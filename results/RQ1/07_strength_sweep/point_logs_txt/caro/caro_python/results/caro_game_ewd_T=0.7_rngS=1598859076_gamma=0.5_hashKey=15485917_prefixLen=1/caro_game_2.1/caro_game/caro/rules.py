"""Pure rules for determining win conditions in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the four principal directions: horizontal,
    vertical, diagonal down-right, and diagonal up-right.

    Args:
        board: The game board to examine.
        row: The row index where the stone is placed.
        col: The column index where the stone is placed.
        player: The player who placed the stone.

    Returns:
        True if a line of five or more stones exists in any direction,
        including the newly placed stone; False otherwise.

    Note:
        The function assumes that the placement at (row, col) is valid
        and that the cell is occupied by the given player. It only checks
        for lines extending from this position in the four cardinal directions.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    )

    for delta_row, delta_col in directions:
        count = 1  # Start counting with the current stone
        
        # Check in the positive direction (e.g., right, down-right)
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
            
        # Check in the negative direction (e.g., left, up-left)
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
            
        # If we have 5 or more stones in a line, we have a win
        if count >= 5:
            return True
            
    return False