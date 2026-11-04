"""Pure rules implementation for the Caro game."""

from typing import List, Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal, vertical,
    and two diagonals) to determine if a winning line is formed.

    Args:
        board: The Board instance containing the current game state.
        row: The row coordinate where the player intends to place their stone.
        col: The column coordinate where the player intends to place their stone.
        player: The player who is making the move.

    Returns:
        True if the move creates a line of 5 or more stones in any of the
        four principal directions, False otherwise.

    Note:
        This function reads the board via get_cell and in_bounds exclusively.
        It makes no modifications to the board or any other game state.
    """
    # Define the four directional vectors: right, down, down-right, down-left
    directions: List[Tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (1, -1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
        # Count in positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
            
        # Count in negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
            
        if count >= 5:
            return True
    
    return False