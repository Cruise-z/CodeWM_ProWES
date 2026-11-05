"""Orchestration engine for the Caro game.

This module implements the CaroGame class which orchestrates the game state,
validates moves, handles turns, detects wins/draws, and manages the game history.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Main game engine for Caro (Five-in-a-Row) game logic.

    This class handles all game state management including:
    - Board operations
    - Player turns
    - Move validation
    - Win/draw detection
    - Game history tracking
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board (default 15)
            first_player: The player who starts the game (default Player.X)
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        Validates the move according to Caro game rules and updates the game state.
        Raises exceptions if the move is invalid or the game is over.

        Args:
            row: The row index where the move is to be made
            col: The column index where the move is to be made

        Raises:
            GameOverError: If the game has already ended (win or draw)
            InvalidMoveError: If the move is out-of-bounds or the cell is occupied
        """
        # Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move
        self._board.set_cell(row, col, self._current_player.value)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player - game ends here
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for next turn
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, resets the game state, and prepares for a new game
        with the same starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board as a list of lists of Players or None
        """
        # Convert the raw board representation to match expected type
        matrix = self._board.to_matrix()
        result = []
        for row in matrix:
            converted_row = []
            for cell in row:
                if cell is None:
                    converted_row.append(None)
                else:
                    # Find matching Player enum value
                    player = next((p for p in Player if p.value == cell), None)
                    converted_row.append(player)
            result.append(converted_row)
        return result

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player (Player.X or Player.O)
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game state (Status.IN_PROGRESS, Status.X_WON, etc.)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has ended in a win.

        Returns:
            The winning player (Player.X or Player.O) if game ended in a win,
            None if game is in progress or ended in a draw
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history.

        Returns:
            A shallow copy of the move history list
        """
        return self._history.copy()