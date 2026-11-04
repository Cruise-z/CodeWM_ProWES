"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) forms a line of five or more stones.

    Checks all four principal directions:
    - Horizontal (0, 1)
    - Vertical (1, 0)
    - Diagonal down-right (1, 1)
    - Diagonal up-right (-1, 1)

    The function counts including the newly placed stone at (row, col).

    Args:
        board: The game board instance
        row: The row coordinate where the stone is placed
        col: The column coordinate where the stone is placed
        player: The player placing the stone

    Returns:
        True if a continuous line of five or more stones exists in any direction,
        False otherwise
    """
    # Define the four directions to check: horizontal, vertical, and two diagonals
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Start counting with the placed stone
        
        # Count in the positive direction
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col) 
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col
        
        # Count in the negative direction
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col) 
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col
        
        # If we have five or more stones in this direction, we have a win
        if count >= 5:
            return True
    
    return False