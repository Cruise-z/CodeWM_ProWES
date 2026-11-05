"""Domain-specific exceptions for Caro game logic.

Provides custom exceptions for signalinginvalid move operations
and attempt to make moves in completed games.
"""
# Copyright 2023, by Vladimir Kolobovsky.  All rights reserved.


class InvalidMoveError(Exception):
    """Exception raised when a move is invalid.

    This error is thrown when a move cannot be made, either because
    it's outside the board limits or the targeted position is already occupied,
    and it's during an ongoing game.
    """


class GameOverError(Exception):
    """Exception raised when attempting to make a move in an already-finished game.

    This error is thrown when trying to make a move after thegame
    is already over (either due toa win or draw).
    """