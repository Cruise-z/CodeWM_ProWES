"""Orchestration engine for the Caro game."""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.move import Move
    from caro.types import Player, Status

from caro.board import Board
from caro.move import Move
from caro.types import Player, Status
from caro.rules import has_five_or_more
from caro.errors import InvalidMoveError, GameOverError


class CaroGame:
    """Orchestrates the Caro game state and logic.

    Manages game turns, validates moves, handles win/draw conditions, 
    updates the board and history, and resets the game state.
    """

    def __init__(
        self,
        size: int = 15,
        first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame.

        Args:
            size: The size of the square board (default is 15).
            first_player: Player who starts the game (default is X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        Validates the move against all rules and applies it.
        Updates the game state accordingly.

        Raises:
            GameOverError: When trying to move while game is already over.
            InvalidMoveError: When the move position is out-of-bounds or 
                              cell is already occupied.

        Note:
            After the move, if a player has five or more stones in a line, 
            the player wins. If the board becomes full without a winner, it's a draw.
        """
        # 1st validation: Is game already over?
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2nd validation: Is target position valid?
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3rd validation: Is target cell available?
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; apply the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win condition before determining next state
        won = has_five_or_more(self._board, row, col, self._current_player)
        if won:
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Continue game; switch players
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        Board becomes empty, history is cleared, game state is IN_PROGRESS,
        and the starting player remains the same as originally initialized.
        """
        # Re-initialize board and reset state
        self._board = Board(self._board.size)  
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []
        
    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a snapshot of the current board.

        Returns:
            A matrix representing the current state of all cells in board.
        """
        # Using the Board object to avoid exposing direct mutable reference 
        # and provide defensive copy through to_matrix
        matrix_view = self._board.to_matrix() 
        # Map string values back to Player enum objects
        # This is safe since we know the only non-empty values come from Player.value strings
        # and we're assuming the Board internal consistency is maintained by this engine
        converted_view = []
        for row in matrix_view:
            new_row = []
            for val in row:
                new_row.append(Player(val) if val else None)
            converted_view.append(new_row)    
        return converted_view

    def current_player(self) -> Player:
        """Retrieve current player making next move.

        Returns:
            Player who should make the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve current status of the game.

        Returns:
            Status indicating current game state.
        """
        return self._status
        
    def winner(self) -> Optional[Player]:
        """Retrieve winner if game was won.

        Returns:
            Player who won the game or None if game isn't won yet nor is a draw.
        """
        return self._winner 

    def history(self) -> List[Move]:
        """Retrieve a list of all played moves in order.

        Returns:
            A new list with copies of all Moves played so far.
        """
        # Defensive copy to prevent modification of private history list by clients
        # Since Move is a frozen dataclass we don't need a deep copy, shallow sufficient
        # but returning a list copy is safer than exposing self._history directly
        
        # We can just pass a new instance of list with same contents
        # because tuples and dataclasses (including our frozen Move) are immutable, thus safe 
        # for shallow copying
        return list(self._history)