"""Pure rules for determining game outcomes in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the four principal directions: horizontal, vertical,
    and two diagonals, counting the total number of consecutive stones including
    the newly placed one at (row, col).

    Args:
        board: The board instance to examine.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player placing the stone.

    Returns:
        True if a line of five or more stones is formed, False otherwise.

    Note:
        The function assumes that the placement at (row, col) is already validated
        and that the cell at (row, col) belongs to the given player. It only checks
        for the existence of a valid line.
    """
    # Define the four directional vectors: horizontal, vertical, and two diagonals
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Right
        (1, 0),   # Down
        (1, 1),   # Down-right
        (-1, 1),  # Up-right
    )

    # Check each direction for a potential line of five or more stones
    for dr, dc in directions:
        count = 1  # Start count at 1, as we're counting the placed stone
        
        # Check positive direction (forward)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check negative direction (backward)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # Early termination: if a valid line is found
        if count >= 5:
            return True
    
    return False