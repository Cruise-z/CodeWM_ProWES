"""
Orchestration engine for the Caro (Gomoku) game.

This module implements the CaroGame class, which coordinates the gameplay logic,
including move validation, game state transitions, win detection, and game reset.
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
    Represents the Caro (Gomoku) game engine.
    
    This class manages the game state, including the board, current player,
    game status, and move history. It enforces game rules and handles state
    transitions during gameplay.
    
    Attributes:
        _board (Board): The game board representation.
        _current_player (Player): The player whose turn it currently is.
        _first_player (Player): The player who starts the game.
        _status (Status): Current game status (in progress, win, draw).
        _winner (Player | None): The winning player if the game has ended.
        _history (list[Move]): List of all moves made in the game.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.
        
        Args:
            size (int): The dimension of the square board. Defaults to 15.
            first_player (Player): The player to go first. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history: List[Move] = []
        
    def move(self, row: int, col: int) -> None:
        """
        Execute a player move at the specified coordinates.
        
        This method handles move validation according to strict precedence:
        1) If game is not in progress, raise GameOverError
        2) If coordinates are out of bounds, raise InvalidMoveError
        3) If cell is occupied, raise InvalidMoveError
        4) Place the player's stone and update state
        
        Args:
            row (int): The zero-based row index of the cell to play.
            col (int): The zero-based column index of the cell to play.
            
        Raises:
            GameOverError: If the game has already ended (won/draw).
            InvalidMoveError: If move is invalid (bounds or occupied cell).
        """
        # Step 1: Game over check - enforce precedence
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move when the game is not in progress")
        
        # Step 2: Boundary check
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Coordinates are outside the board boundaries")
        
        # Step 3: Occupancy check
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Cell at coordinates is already occupied")
        
        # Step 4: Make move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)
        
        # Step 5: Win detection
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set appropriate win status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT change current player when someone wins
            return
        
        # Step 6: Draw detection
        if self._board.is_full():
            self._status = Status.DRAW
            return
        
        # Step 7: Switch players if still in progress
        if self._status == Status.IN_PROGRESS:
            self._current_player = Player.O if self._current_player == Player.X else Player.X
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        This method clears the board, resets the history, and restores 
        initial game conditions including the starting player.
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
        Get the current game status.
        
        Returns:
            Status: The game status (in progress, win, draw).
        """
        return self._status
        
    def winner(self) -> 'Player | None':
        """
        Get the winner of the game, if any.
        
        Returns:
            Player | None: The winning player if game ended in a win, otherwise None.
        """
        return self._winner
        
    def history(self) -> List[Move]:
        """
        Get a shallow copy of the move history.
        
        Returns:
            list[Move]: A list containing all the moves made in the game so far.
        """
        return self._history[:]  # Shallow copy