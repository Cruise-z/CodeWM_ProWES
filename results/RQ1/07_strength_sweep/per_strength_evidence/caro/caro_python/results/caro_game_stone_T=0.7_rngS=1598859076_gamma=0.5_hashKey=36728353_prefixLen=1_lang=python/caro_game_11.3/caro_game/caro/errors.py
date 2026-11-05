"""Domain-specific exceptions for Caro game logic.

Provides custom exceptions for signalinginvalid move operations
and attempt to make moves in completed games.
"""
# Copyright 2023, by Vladimir Kolobovsky.  All rights reserved.


class InvalidMoveError(Exception):
    """Exception raised when a move is invalid.

    This error is thrown when a move cannot be made, either because
    it's outside the board boundaries or the targeted position is already occupied.
    This error is only relevant during an ongoing game (IN_PROGRESS).
    """


class GameOverError(Exception):
    """Exception raised when attempting to make a move in a completed game.

    This error is thrown when trying to make a move after the game has already
    concluded, whether it's won by X, O, or drawn. The only valid operation
    at this point is to call reset() to start anew.
    """