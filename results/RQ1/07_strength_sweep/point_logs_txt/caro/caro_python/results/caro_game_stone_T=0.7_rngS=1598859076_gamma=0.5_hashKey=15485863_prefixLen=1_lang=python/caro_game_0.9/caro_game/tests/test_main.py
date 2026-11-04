"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine through
protocol-level tests that ensure runtime wiring, validation precedence,
canonical nine-move win, reset behavior, and error handling.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the canonical demo
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by X
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 10


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X_WON
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Create a new game and make a move that puts us in bounds but not empty
    game2 = CaroGame()
    
    # Make first move to occupy a cell
    game2.move(7, 7)
    
    # Attempt to move to same cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(7, 7)
    
    # Attempt to move outside bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(15, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in horizontal win on ninth move."""
    # Create a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Sequence that leads to horizontal win for X
    moves = [
        (7, 6),  # X plays at (7,6)
        (7, 5),  # O plays at (7,5)
        (7, 7),  # X plays at (7,7)
        (7, 4),  # O plays at (7,4)
        (7, 8),  # X plays at (7,8)
        (7, 3),  # O plays at (7,3)
        (7, 9),  # X plays at (7,9)
        (7, 2),  # O plays at (7,2)
        (7, 10), # X plays at (7,10) - completes 5 in a row
    ]
    
    # Make first 8 moves, none should result in win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # Game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Make the ninth move - this should result in win
    game.move(*moves[-1])  # Last move
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to initial clean state."""
    # Start with canonical demo
    original_game = run_demo()
    
    # Reset the game
    original_game.reset()
    
    # After reset, game should be in initial state
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X
    assert len(original_game.history()) == 0
    
    # Board should be empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Reset again to ensure idempotency
    original_game.reset()
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X
    assert len(original_game.history()) == 0