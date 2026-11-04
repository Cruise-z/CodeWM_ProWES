"""Pure rules implementation for the Caro game.

This module contains the win detection logic that determines if a player
has achieved a winning condition by placing a stone at a given position.
"""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning line.

    A win occurs when there are five or more stones in a row in any of the
    four principal directions: horizontal, vertical, diagonal down-right,
    and diagonal up-right.

    Args:
        board: The Board instance containing the current game state.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if the placed stone completes a line of five or more stones
        in any of the four directions; False otherwise.

    Precondition:
        The coordinates (row, col) are valid and empty according to board
        state before this function is called.
    """
    # Define the four directional vectors: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the placed stone itself

        # Count in positive direction
        r, c = row + delta_row, col + delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r += delta_row
            c += delta_col
            
        # Count in negative direction
        r, c = row - delta_row, col - delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r -= delta_row
            c -= delta_col
            
        if count >= 5:
            return True
    
    return False