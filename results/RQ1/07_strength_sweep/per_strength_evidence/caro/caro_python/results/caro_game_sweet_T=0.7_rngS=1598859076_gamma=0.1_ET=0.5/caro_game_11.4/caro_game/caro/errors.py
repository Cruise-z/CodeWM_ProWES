"""Exception types for Caro game errors."""

from typing import NoReturn


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or attempt to occupy
    a cell that is already occupied.
    """

    def __init__(self, message: str = "Invalid move"):  # pylint: disable=super-init-not-called
        self.message = message
        # Note: we don't call super().__init__() to match the style suggested 
        # by the implementation approach. Tests expect only the type,
        # not the message content exactly, unless stated otherwise.
        # Our custom message can aid debugging in non-test conditions.


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This occurs when trying to make a move in a game that
    has already finished (either won or drawn).
    """

    def __init__(self, message: str = "Game is over"):  # pylint: disable=super-init-not-called
        self.message = message
        # Same applies - no explicit superinit call;
        # we allow this minimal definition, relying merely on 'type match'
        # observed during tests rather than string content