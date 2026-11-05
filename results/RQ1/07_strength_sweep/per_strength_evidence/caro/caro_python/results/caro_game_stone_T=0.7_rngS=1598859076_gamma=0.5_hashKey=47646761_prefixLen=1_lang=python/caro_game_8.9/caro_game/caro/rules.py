"""
Win detection rules for the CaroGame.

This module contains the primary game rule for determining
if a player has formed a winning sequence ( five or more stones
in a continuous line) after placing a stone.
"""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning sequence.
    
    A win occurs if five or more stones of the same type are positioned
    consecutively in any of the four principal directions:
      - Horizontal (left/right)
      - Vertical (up/down)
      - Diagonal down-right (bottom-left to top-right)
      - Diagonal down-left (bottom-right to top-left)
      
    This includes counting the most recently placed stone at (row, col).

    Args:
        board (Board): The game board to evaluate.
        row (int): Row index of the most recently placed stone.
        col (int): Column index of the most recently placed stone.
        player (Player): The player whose stone is being placed.
        
    Returns:
        bool: True if this move resulted in a winning sequence, False otherwise.
    """
    if not board.in_bounds(row, col):
        return False

    if board.get_cell(row, col) != player:
        return False

    # Define four directional offsets: Right, Down, Down-Right, Down-Left
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (1, -1)   # diagonal down-left
    ]

    for dr, dc in directions:
        # Count stones in this direction
        count = 1  # Include current stone
        # Count forwards
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
        # Count backwards
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        if count >= 5:
            return True

    return False