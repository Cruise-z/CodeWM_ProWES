"""Pure rules implementation for the Caro game.

This module contains the logic for determining if a move results in a win
by checking if there are five or more stones of the same player in a row
in any of the four principal directions.
"""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning line.

    A win is detected when there are five or more stones of the same player
    aligned in any of the four principal directions:
    - Horizontal (0, 1)
    - Vertical (1, 0)
    - Diagonal down-right (1, 1)
    - Diagonal up-right (-1, 1)

    Args:
        board: The game board to analyze.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if the player has five or more stones in a line through (row, col),
        False otherwise.
    """
    # Define the four directional vectors: right, down, down-right, down-left
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for dx, dy in directions:
        count = 1  # Count the newly placed stone
        
        # Count in positive direction
        r, c = row + dx, col + dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dx
            c += dy
            
        # Count in negative direction
        r, c = row - dx, col - dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dx
            c -= dy
            
        if count >= 5:
            return True
    
    return False