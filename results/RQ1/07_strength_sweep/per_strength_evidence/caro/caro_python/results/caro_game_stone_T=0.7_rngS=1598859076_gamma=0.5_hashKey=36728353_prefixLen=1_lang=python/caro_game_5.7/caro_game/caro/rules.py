"""Pure rules implementation for Caro game win detection.

This module contains the logic for determining if a move creates a winning
condition in the Caro game. The rule is applied whenever a player makes a
move to check if that player has five or more stones in a row in any of
the four principal directions.
"""

from typing import List, Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning line.

    A win is determined by having at least five consecutive stones in a
    straight line in one of four possible directions:
    - Horizontal (rightward)
    - Vertical (downward)
    - Diagonal (down-right)
    - Diagonal (up-right)

    This function counts the stones (including the newly placed one) in
    each direction and returns True if any line reaches five or more stones.

    Args:
        board: The Board instance on which the check is performed.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if the player has five or more stones in a line through
        the newly placed stone, False otherwise.

    Precondition:
        This function is called only when the player just successfully
        placed a stone at (row, col). Therefore, it is not necessary
        to check if the placement itself is valid here.
    """
    directions: List[Tuple[int, int]] = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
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