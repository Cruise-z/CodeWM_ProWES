"""
Pure rule definitions for the CaroGame.

This module contains the primary game rule: has_five_or_more,
which determines if a player haswon by creating a continuous
line of at least five stones in any direction.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from.caro.board import Board
    from.caro.types import Player


def has_five_or_more(
    board: 'Board',
    row: int,
    col: int,
    player: 'Player'
) -> bool:
    """
    Determine if placing a stone of the specified player at (row, col)
    results in a continuous line of at least five stones in any direction.
    
    This rule checks all four principal directions:
        - Horizontal (left-right)
        - Vertical (up-down)
        - Diagonal down-right
        - Diagonal up-right
    
    A stone counts toward its own line, so a placement resulting in exactly
    a five-piece contiguous chain is valid.
    
    This method is pure: it makes no side-effects, reads only through
    Board's public accessors, and can safely take the board as a parameter
    without requiring mutation or shared state.
    
    Arguments:
        board (Board): An instance providing the board configuration.
        row (int): Row index of the new stone.
        col (int): Column index of the new stone.
        player (Player): Which player is making their move.
            Used exclusively to identify the stones in the board.
            It is not validated for membership in the current players.
            It is also never written into board.
            It is also not validated for validity (should be X or Y).
            
            If player is not valid, this rule will still work correctly
               (as it just counts stones equal to this value)
    
    Returns:
        bool: True if at least five stones in a continuous
              sequence including the new stone are found in
              any principal axis (including diagonals).
    """
    directions = [
        (0,  1),  # horizontal right
        (1,  0),  # vertical down
        (1,  1),  # diagonal down right
        (-1, 1),  # diagonal up right
    ]
    
    for dr, dc in directions:
        # Count stones in the current direction (including newly added)
        # Start with 1 for current placement
        count = 1
          
        # Count forwards
        for i in range(1, 5):
            r = row + dr * i
            c = col + dc * i
          
            if board.in_bounds(r, c) and board.get_cell(r, c) == player:
                  count += 1
              else:
                  break
                
        # Count backwards
          for i in range(1, 5):
              r = row - dr * i
              c = col - dc * i
          
              if board.in_bounds(r, c) and board.get_cell(r, c) == player:
                  count += 1
              else:
                  break
  
        # If we found at least 5 in a continuous sequence, return True
          if count >= 5:
              return True
    
    return False