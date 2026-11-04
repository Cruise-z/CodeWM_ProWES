"""Pure rules implementation for the Caro game."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function checks all four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The game board instance.
        row: The row coordinate where the move is being made.
        col: The column coordinate where the move is being made.
        player: The player who is making the move.

    Returns:
        True if placing the player's stone at (row, col) creates a line of
        five or more stones in any of the four directions, False otherwise.
    """
    # Define the four directional vectors
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]

    for dx, dy in directions:
        count = 1  # Count the newly placed stone
        
        # Check in positive direction (e.g., right if dx=0, dy=1)
        r, c = row + dx, col + dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r, c = r + dx, c + dy
            
        # Check in negative direction (e.g., left if dx=0, dy=1)
        r, c = row - dx, col - dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r, c = r - dx, c - dy
            
        if count >= 5:
            return True
            
    return False