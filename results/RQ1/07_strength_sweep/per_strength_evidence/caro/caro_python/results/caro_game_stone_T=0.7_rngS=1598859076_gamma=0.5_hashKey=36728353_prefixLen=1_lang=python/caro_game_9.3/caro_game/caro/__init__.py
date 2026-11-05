"""Public API for the Caro game module.

Exports all public classes,enums, and exceptions used by the Caro game.
"""
from .errors import (
    InvalidMoveError,
    GameOverError,
)
from .types import (
    Player,
    Status,
)
from .move import Move
from .game import CaroGame

# Ensure that the module doesn't execute any logic at import time
# by placing any initialization inside functions or checking if
# it's run directly.
if __name__ == "__main__":
    pass