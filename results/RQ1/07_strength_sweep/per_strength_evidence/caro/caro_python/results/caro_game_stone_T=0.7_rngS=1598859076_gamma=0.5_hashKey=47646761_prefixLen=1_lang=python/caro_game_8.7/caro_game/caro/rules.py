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
    
    A win occurs when there are five or more stones in a continuous
    straight line (horizontally, vertically, or diagonally) originating
    from the most recently placed stone.
    
    This check considers four principal directional lines:
        - Horizontal (0, 1)
        - Vertical (1, 0)
        - Diagonal down-right (1, 1)
        - Diagonal up-right (-1, 1)
    
    Each direction is checked by:
        1) Starting at the new stone's position
        2) Looking in the specified delta (row_offset, col_offset) until
           reaching the board edge or a cell not occupied by the same player
           (including empty positions)
        3) Tally the number of contiguous stones of the same type
           (including newly added one)
        4) Return True if count >= 5
    
    This method is pure and side effect-free; no modifications or state changes
    occur during execution. It only consults Board methods to inspect board content.
    
    Examples:
        >>> board = Board(15)
        >>> player = Player.X
        >>> board.set_cell(0, 0, player)
        >>> board.set_cell(0, 1, player)
        >>> board.set_cell(0, 2, player)
        >>> board.set_cell(0, 3, player)
        >>> board.set_cell(0, 4, player)
        >>> result = has_five_or_more(board, 0, 5, player)
        >>> result
        True
    
    Notes:
        - Assumes that (row, col) is valid and occupied with 'player';
          the caller must ensure this prior to calling.
        - Does not perform any validation on inputs; callers must
          provide proper board and position arguments.
        - Directional deltas must be one of { (-1, 1), (0, 1), (1, 0), (1, 1) }
    
    Arguments:
        board (Board): Instance of Board containing current game configuration.
        row (int): Row coordinate where last stone is placed.
        col (int): Column coord where last stone is placed.
        player (Player): Which player just moved.
    
    Return:
        bool: True if player has at least five stones in a continuous sequence;
              False if not.
    """
    # Define four principal directional offsets to check
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    # For each direction, count contiguous stones including the latest placement
    for dr, dc in directions:
        # Count forward from current placement
        counter = 1  # Start with the new stone
        # Forward direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            counter += 1
            r, c = r + dr, c + dc
            
        # Backwards direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            counter += 1
            r, c = r - dr, c - dc
            
        # If we found 5 or more stones in this direction, it's a win
        if counter >= 5:
            return True
            
    return False