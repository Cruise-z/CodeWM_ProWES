"""Pure rule implementation for detecting wins in the Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) forms a line of five or more stones.

    Checks all four principal directions:
    - horizontal (0, 1)
    - vertical (1, 0)
    - diagonal down-right (1, 1)
    - diagonal up-right (-1, 1)

    Args:
        board: The game board to evaluate.
        row: The row coordinate where the new stone is placed.
        col: The column coordinate where the new stone is placed.
        player: The player whose stone was placed.

    Returns:
        True if a continuous line of five or more stones (including the new one) exists
        in any direction, False otherwise.
    """
    # Define the four directions to check: (row_delta, col_delta)
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    )
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
        # Count in the positive direction (starting from the placed stone)
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col) 
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col
        
        # Count in the negative direction (opposite to the placed stone)
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col)
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col
        
        # If count is five or more, we have a win
        if count >= 5:
            return True
    
    return False