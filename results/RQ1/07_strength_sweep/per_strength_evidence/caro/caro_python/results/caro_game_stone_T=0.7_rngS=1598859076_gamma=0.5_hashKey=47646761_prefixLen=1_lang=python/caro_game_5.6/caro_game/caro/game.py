"""
Orchestration engine for the Caro game implementation.

This module contains the CaroGame class which orchestrates the gameplay,
managing board updates, player turns, win detection, and game state transitions.
"""

from typing import List, TYPE_CHECKING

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
    """
    Represents the Caro (Five in a Row) game engine.
    
    This class handles game orchestration including turn management,
    move validation, win detection, and game state transitions.
    
    Attributes:
        _board (Board): The game board representation.
        _current_player (Player): The player whose turn it currently is.
        _first_player (Player): The player who starts the game.
        _status (Status): Current game status (in progress, win, draw).
        _winner (Player | None): The winning player if game is won, otherwise None.
        _history (list[Move]): List of all moves made in the current game.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.
        
        Args:
            size (int): The size of the board (defaults to 15 for a standard game).
            first_player (Player): The player to start the game (defaults to Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []
        
    def move(self, row: int, col: int) -> None:
        """
        Execute a move for the current player at the specified coordinates.
        
        Args:
            row (int): The zero-based row index of the cell where the move is placed.
            col (int): The zero-based column index of the cell where the move is placed.
            
        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or on an occupied cell).
            
        Note:
            After a successful move, if the player has won, their turn will not be switched.
            If the board fills without anyone winning, it's a draw.
        """
        # Step 1: Check if the game is still in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a completed game")
        
        # Step 2: Validate the requested coordinates are on the board
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Coordinates are outside the board bounds")
        
        # Step 3: Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is already occupied")
        
        # Step 4: Make the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)
        
        # Step 5: Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set the status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT switch player since the game is now over
            return
        
        # Step 6: Check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return
            
        # Step 7: Switch to next player
        self._current_player = Player.O if self._current_player == Player.X else Player.X
        
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        This method clears the board, resets the player turn to the starting player,
        clears the history, and resets the status to in-progress.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []
        
    def board(self) -> List[List['Player | None']]:
        """
        Get a snapshot of the current board state.
        
        Returns:
            list[list[Player | None]]: A deep copy of the board's grid.
        """
        return self._board.to_matrix()
        
    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is.
        
        Returns:
            Player: The player whose turn it is.
        """
        return self._current_player
        
    def status(self) -> Status:
        """
        Get the current status of the game.
        
        Returns:
            Status: The game status (in progress, win, draw).
        """
        return self._status
        
    def winner(self) -> Player | None:
        """
        Get the player who won the game, if any.
        
        Returns:
            Player | None: The winning player if the game has been won, None otherwise.
        """
        return self._winner
        
    def history(self) -> List[Move]:
        """
        Get the history of all moves made in the current game.
        
        Returns:
            list[Move]: A shallow copy of the history list.
        """
        return self._history[:]  # Return a shallow copy