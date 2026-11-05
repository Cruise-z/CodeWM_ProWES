"""Pure rules for detecting wins in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The game board to analyze.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more stones in a line including the new stone,
        False otherwise.

    Note:
        This function assumes the stone was already placed at (row, col).
        It only checks if this placement completes a winning line.
    """
    # Define the four directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))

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
            
        # If we found 5 or more stones in a line, return True
        if count >= 5:
            return True
            
    return False