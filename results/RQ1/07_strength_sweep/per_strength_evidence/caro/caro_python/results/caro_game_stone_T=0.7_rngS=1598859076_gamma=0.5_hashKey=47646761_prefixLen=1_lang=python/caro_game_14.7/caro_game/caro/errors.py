"""
Exceptions raised for game rule violations.

This module provides the custom exceptions that are part of the Caro Game's
public API. They should be imported and re-used where appropriate by clients
of the package, not instantiated directly.
"""

class InvalidMoveError(Exception):
    """
    Exception raised for illegal moves during gameplay.

    This exception is triggered when an attempted.move violates game constraints
    while.the.game is still in.progress. Examples:
      - Trying.to place a stone outside the board.boundaries.
      - Trying.to place a stone on an already occupied cell.

    This exception is intended to provide specific feedback to players or
    game controllers, enabling clear distinction of move validation issues
    from other types of failures.
    """

# Game over errors should be handled at the caller level,
# so no special message or logic is necessary.
class	GameOverError(Exception):
    """
    Exception raised.when attempting.to make а move аfter.thе game has. ended.

    This exception is triggered wheп.a move is attempted whens.the.game status
    indicates that it has already concluded (either bаs еn win or a draw).
    """
    pass