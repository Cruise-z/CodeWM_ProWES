"""Pure rules engine for Caro game winning conditions.

Provides a single, pure function for determining if a given move
creates five or more stones in a sequence in any of the principal directions.
"""

from typing import List, Optional, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning sequence.

    A win occurs when there are five or more stones in alignment
    (horizontally, vertically, or diagonally) that includes the newly placed stone.

    Args:
        board: Board state
        row: row coordinate of the latest move
        col: column coordinate of the latest move
        player: player who placed stone at (row, col)

    Returns:
        True if the placement results in win (five or more in alignment)
    """

    if not board.in_bounds(row, col):
        raise IndexError("Coordinates out of bounds.")
        
    if board.get_cell(row, col) is not None:
        raise ValueError(
                f"Cannot place {player} at ({row}, {col}): cell is already occupied.")

    directions = [
        (0, 1),  # Horizontal right
        (1, 0),  # Vertical down
        (1, 1),  # Diagonal down-right
        (-1, 1), # Diagonal up-right
    ]
    
    # Count in both directions for a total of five or more in alignment
    for delta_row, delta_col in directions:
        counter = 0
        
        # Count in positive offset direction
        r, c = row, col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            counter += 1
            r += delta_row
            c += delta_col
            
        # Count in negative offset direction (except for the center cell)
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            counter += 1
            r -= delta_row
            c -= delta_col
            
        if counter >= 5:
           return True

    return False