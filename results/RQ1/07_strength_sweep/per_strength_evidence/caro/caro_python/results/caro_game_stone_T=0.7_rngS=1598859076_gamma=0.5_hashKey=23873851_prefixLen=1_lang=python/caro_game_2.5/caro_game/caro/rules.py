"""Pure rules for Caro game win detection.

This module contains the implementation of the win detection logic for the Caro game.
It provides a function to determine if a move creates a winning condition by forming
five or more stones in a row in any of the four principal directions.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function checks all four principal directions (horizontal, vertical,
    diagonal down-right, diagonal up-right) to see if placing the player's stone
    at the specified position creates a continuous line of five or more stones.

    Args:
        board: The game board to check
        row: The row coordinate where the move was made
        col: The column coordinate where the move was made
        player: The player who made the move

    Returns:
        True if a line of five or more stones is formed, False otherwise

    Note:
        This function assumes the move is valid and the cell at (row, col) is
        occupied by the given player. It only checks the four directions from
        the placed stone.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    # For each direction, count consecutive stones including the placed one
    for dr, dc in directions:
        count = 1  # Count the placed stone itself
        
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
            
        # If we found five or more stones in a line, return True
        if count >= 5:
            return True
            
    return False