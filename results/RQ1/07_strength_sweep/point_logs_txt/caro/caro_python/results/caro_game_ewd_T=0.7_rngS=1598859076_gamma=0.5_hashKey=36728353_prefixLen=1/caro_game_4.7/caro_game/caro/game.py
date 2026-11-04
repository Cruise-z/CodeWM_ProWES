"""Engine implementation for the Caro game.

This module implements the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state
transitions.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine managing board state, turn order, and game logic.

    This class encapsulates all game-related business logic, ensuring that
    moves follow proper validation precedence, players take turns correctly,
    and wins/draws are detected accurately according to Caro rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game with specified board size and first player.

        Args:
            size: Width and height of the square board (default is 15).
            first_player: Player who makes the first move (default is X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified coordinates.

        This method enforces strict validation precedence:
        1. First check if the game is already over (raise GameOverError)
        2. Then validate coordinates are in bounds
        3. Then ensure the target cell is empty
        4. If valid, update the board and evaluate win/draw conditions
        
        Args:
            row: Target row coordinate.
            col: Target column coordinate.

        Raises:
            GameOverError: If the game has already ended (won/draw).
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        # Step 1: Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move when the game has ended.")

        # Step 2: Validate coordinates are in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Move coordinates are out of bounds.")

        # Step 3: Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Cannot place a piece on an occupied cell.")

        # All validations passed, proceed with the move
        self._board.set_cell(row, col, self._current_player)

        # Record this move in history
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Step 4: Check for a win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update game state: mark winner and end game
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle current player because game is now over
            return

        # Step 5: Check for a draw condition
        if self._board.is_full():
            self._status = Status.DRAW
            # Do NOT toggle current player because game is now over
            return

        # Step 6: If no win or draw, proceed to next player
        self._toggle_current_player()

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, history, and restores initial game settings.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board grid representation.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is making the next move.

        Returns:
            The active player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The game state (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.

        Returns:
            The winning player (Player.X or Player.O) or None if the
            game is in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of all moves made in the current game session.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history[:]

    def _toggle_current_player(self) -> None:
        """Switch the current player to the other player.

        This helper method is called internally when a move is valid
        and does not result in an immediate win or draw.
        """
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X