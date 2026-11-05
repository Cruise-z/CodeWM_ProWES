"""Pure rules implementation for the Caro game."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions from the newly placed stone:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1), and diagonal up-right (-1,1).

    Args:
        board: The game board to analyze.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more consecutive stones of the same player in any
        of the four directions, False otherwise.

    Note:
        This function assumes the placement is valid (i.e., the cell is empty
        and within bounds). It only checks the lines passing through the new stone.
    """
    # Define the four directional vectors: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for dr, dc in directions:
        count = 1  # Count the newly placed stone
        
        # Check in the positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found 5 or more stones in this direction, return True
        if count >= 5:
            return True
            
    return False