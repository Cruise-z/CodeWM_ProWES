"""Pure rule implementation for detecting wins in the Caro game."""

from typing import List, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) creates a line of five or more stones.

    Checks all four principal directions: horizontal, vertical, and two diagonals.
    The stone placed at (row, col) is included in the count.

    Args:
        board: The game board to analyze.
        row: The row coordinate where the new stone is placed.
        col: The column coordinate where the new stone is placed.
        player: The player placing the stone.

    Returns:
        True if there are at least 5 stones in a row (including the newly placed one)
        in any of the four directions, False otherwise.
    """
    # Define the four directions: right, down, down-right, down-left
    directions: List[Tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (1, -1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count includes the newly placed stone
        
        # Count in the positive direction
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col
        
        # Count in the negative direction
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col
        
        # If we have 5 or more, we have a win
        if count >= 5:
            return True
    
    return False