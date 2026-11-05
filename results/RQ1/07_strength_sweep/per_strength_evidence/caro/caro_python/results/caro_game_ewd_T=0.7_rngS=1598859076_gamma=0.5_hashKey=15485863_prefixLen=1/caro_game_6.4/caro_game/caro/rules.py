"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import List
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a player's marker at (row, col) forms a continuous line of five or more stones.

    Checks all four primary directions:
    - horizontal: (0, 1)
    - vertical: (1, 0)
    - diagonal down-right: (1, 1)
    - diagonal up-right: (-1, 1)

    The function considers the newly placed stone as part of the potential line.

    Args:
        board: The game board where the check is performed.
        row: The row coordinate where the new stone is placed.
        col: The column coordinate where the new stone is placed.
        player: The player whose stone was just placed.

    Returns:
        True if a continuous line of five or more matching stones (including the new one) exists,
        False otherwise.
    """
    if not board.in_bounds(row, col) or board.get_cell(row, col) != player:
        # The cell is out of bounds or doesn't have a player marker. 
        # It indicates a state inconsistency. 
        # We treat this as a "no line detected"
        return False

    # Define four primary directions to search
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    for delta_row, delta_col in directions:
        count = 1  # Count includes the newly placed stone

        # Search forward along the direction vector
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col)
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col
        
        # Search backwards along the opposite direction vector 
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col)
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col
        
        # If this direction yields five or more, we have a win  
        if count >= 5:
            return True
        
    return False