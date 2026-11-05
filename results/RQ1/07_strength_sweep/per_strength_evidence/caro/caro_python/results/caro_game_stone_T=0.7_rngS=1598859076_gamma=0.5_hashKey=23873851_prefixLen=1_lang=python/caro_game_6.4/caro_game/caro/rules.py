"""Pure rules for the Caro game."""

from typing import List, Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    Checks all four principal directions: horizontal, vertical, diagonal
    down-right, and diagonal up-right. The count includes the newly placed
    stone.

    Args:
        board: The game board to analyze.
        row: The row position where the stone is being placed.
        col: The column position where the stone is being placed.
        player: The player whose stone is being placed.

    Returns:
        True if a line of 5 or more stones is formed, False otherwise.
    """
    # Four directional offsets: right, down, down-right, up-right
    directions: List[Tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for dr, dc in directions:
        count = 1  # Count the newly placed stone itself
        
        # Check in positive direction
        r, c = row + dr, col + dc
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r, c = r + dr, c + dc
        
        # Check in negative direction
        r, c = row - dr, col - dc
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r, c = r - dr, c - dc
        
        if count >= 5:
            return True
    
    return False