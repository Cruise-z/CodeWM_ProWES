"""Test cases for the canonical Caro game demo and core game logic."""

import pytest
from typing import Final
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and produces expected outcome."""
    # Run the canonical demo
    final_game: Final[CaroGame] = run_demo()
    
    # Assert that final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Assert that history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Assert that the last move was by Player X
    assert final_game.history()[-1].player == Player.X
    
    # Assert that current player is still X (as game is won)
    assert final_game.current_player() == Player.X


def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Test that GameOverError is raised before other validations when game is ended."""
    game: Final[CaroGame] = run_demo()  # Should end in X_WIN after 9 moves
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Out of bounds moves (too high)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Board is 15x15, so valid range is 0-14
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Out of bounds moves (negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Make one valid move to get into IN_PROGRESS state
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    
    # Now attempt an out of bounds move again - should fail
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Make first move
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    
    # Try to play at the same position - should fail
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical move sequence results in X win only on the ninth move."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    move_sequence: Final[list[tuple[int, int]]] = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O - blocks the line
        (7, 7),  # X - places far from the blocked one
        (7, 8),  # O
        (7, 9),  # X - now has 5 in horizontal row from (7,5) 
    ]
    
    for i, (row, col) in enumerate(move_sequence):
        game.move(row, col)
        
        # Should not win after first 8 moves
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        # Should win only after last 9th move
        else:
            assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset brings the game back to pristine initial state."""
    game: Final[CaroGame] = run_demo()  # End in X_WIN
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_snapshot = game.board()
    for row in range(len(board_snapshot)):
        for col in range(len(board_snapshot[0])):
            assert board_snapshot[row][col] is None
       
    # History should be cleared
    assert game.history() == []
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
        
    # Current player should be first player (Player.X)
    assert game.current_player() == Player.X
    
    # Should also have correct initial size board (using the default size)
    assert game._board.size == 15  # Accessing private member for test only