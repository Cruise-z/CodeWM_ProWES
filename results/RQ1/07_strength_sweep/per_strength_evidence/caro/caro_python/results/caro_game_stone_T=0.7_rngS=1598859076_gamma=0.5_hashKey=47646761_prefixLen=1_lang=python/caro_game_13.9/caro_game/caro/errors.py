"""
Exceptions raised for game rule violations and illegal operations.

This module contains custom exceptions that are signaled when:
- An invalid move is attempted (InvalidMoveError)
- An operation is performed on a completed game (GameOverError)

These exception classes do not contain any additional functionality
 beyond basic Exception inheritance, serving as distinct error types
 for precise exception matching in the calling context.
"""

class InvalidMoveError(Exception):
    """
    Exception raised for illegal moves during gameplay.

    This exception is triggered when an attempted move violates game constraints,
    including:
        - Moving out of board bounds
        - Moving to an already occupied cell

    This exception is intended to halt processing and signal an illegal action
    without altering game State when the Game is in_progress.
    """

class GameOverError(Exception):
    """
    Exception raised for attempts to play moves when the Game is completed.

    This exception is triggered either:
        - On attempting any further move when the Game status is X_WON, O_WON, orDRAW
    """