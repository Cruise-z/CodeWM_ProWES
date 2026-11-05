"""Pure rules implementation for the Caro game logic.

This module contains the core win detection rule for the Caro game.
It provides a single pure function that determines if a given move
creates five or more stones in a row in any of the four principal directions.
"""

# The module follows the domain decomposition where rules are pure
# functions that should not import from engines or entrypoints.
# They depend only on foundational types and board operations.

__all__ = ["has_five_or_more"]

from typing import Optional
from .types import Player
from .board import Board


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines all four principal directions from the newly placed stone:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1), diagonal up-right (-1,1).

    Args:
        board (Board): The game board to analyze.
        row (int): The row coordinate of the newly placed stone.
        col (int): The column coordinate of the newly placed stone.
        player (Player): The player who placed the stone.

    Returns:
        bool: True if the player has five or more stones connected in any
              of the four primary directions including the newly placed stone;
              False otherwise.
    """
    # Define the four directional vectors: right, down, down-right, up-right
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]

    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
        # Count in positive direction
        r, c = row + delta_row, col + delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r, c = r + delta_row, c + delta_col
            
        # Count in negative direction
        r, c = row - delta_row, col - delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r, c = r - delta_row, c - delta_col
            
        if count >= 5:
            return True
    
    return False