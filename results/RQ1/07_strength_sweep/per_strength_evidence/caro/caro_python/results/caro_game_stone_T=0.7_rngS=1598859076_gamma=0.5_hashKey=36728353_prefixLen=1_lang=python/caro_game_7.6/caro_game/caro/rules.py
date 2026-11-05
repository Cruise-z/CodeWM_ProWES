"""Pure rules implementation for the Caro game.

This module contains the logic for determining if a move creates a winning
condition in the Caro game. The rule is that a player wins by having
five or more stones in a row, column, or diagonal.
"""

from typing import List, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning condition.

    This function examines all four primary directions from the newly placed
    piece: horizontal, vertical, and two diagonals. For each direction, it
    counts how many consecutive stones (including the newly placed one)
    belong to the player. If any of these count to five or more, it's a win.

    Args:
        board: The Board instance containing current state.
        row: The row of the newly placed stone.
        col: The column of the newly placed stone.
        player: The player who placed this stone.

    Returns:
        True if the placement results in five or more stones in a row
        in any of the principal directions, False otherwise.
    """

    # Directions: (delta_row, delta_col) for checking lines
    directions: List[Tuple[int, int]] = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]

    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
        # Count in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
            
        # Count in negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col
            
        if count >= 5:
            return True
    
    return False