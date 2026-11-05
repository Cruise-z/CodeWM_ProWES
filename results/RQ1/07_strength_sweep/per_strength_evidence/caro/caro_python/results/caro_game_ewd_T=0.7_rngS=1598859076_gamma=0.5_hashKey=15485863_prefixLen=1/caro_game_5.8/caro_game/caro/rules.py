"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import List
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) forms five or more connected stones.

    Checks all four principal directions:
    - horizontal (0, 1)
    - vertical (1, 0)
    - diagonal down-right (1, 1)
    - diagonal up-right (-1, 1)

    The stone placed at (row, col) counts toward the total.
    
    Args:
        board: The game board object.
        row: The row coordinate where the new stone is placed.
        col: The column coordinate where the new stone is placed.
        player: The player whose stone is being placed.

    Returns:
        True if there are >= 5 stones connected in any direction including the new one,
        False otherwise.
        
    Precondition:
        The cell at (row, col) is valid and unoccupied.
        This should be validated externally before calling this function.
    """
    # Define four directions to search in: horizontal, vertical, and two diagonals
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    for delta_row, delta_col in directions:
        count = 1  # Count includes the newly placed stone

        # Search forward along the direction
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col) 
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col

        # Search backward along the opposite direction
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col)
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col

        # If we have at least 5 stones in this direction, we have a win
        if count >= 5:
            return True

    return False