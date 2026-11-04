"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine through
protocol-level tests that ensure:
- Runtime wiring works correctly
- The canonical nine-move horizontal win sequence behaves as expected
- Validation precedence is properly enforced
- Reset functionality restores clean state
- Error conditions are handled appropriately
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from caro.errors import GameOverError as ExternalGameOverError
from caro.types import Player as ExternalPlayer, Status as ExternalStatus


def test_runtime_wiring():
    """Verify that Main.run_demo() executes correctly and returns a terminal game state."""
    # Execute the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    
    # Verify board reflects the final state
    board_state = final_game.board()
    assert board_state[7][2] == Player.X  # Last move was at (7, 2)
    assert board_state[7][3] == Player.X  # Winning line continues
    assert board_state[7][4] == Player.X
    assert board_state[7][5] == Player.X
    assert board_state[7][6] == Player.X
    assert board_state[7][7] == Player.O
    assert board_state[7][8] == Player.O
    assert board_state[7][9] == Player.O
    assert board_state[7][10] == Player.O


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when game is over."""
    # Create a game and play it to completion
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - Win
    ]
    
    # Play all moves to end game
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(ExternalGameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move on an IN_PROGRESS game
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row too large
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column too large
    
    # Test occupied cell
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to overwrite


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in X winning on the ninth move."""
    # Play the canonical sequence
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - Should win here
    ]
    
    # Check game state before final move
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        if i < 7:  # Not yet at the winning move
            assert len(game.history()) == i + 1
    
    # Make final move that should cause X to win
    game.move(7, 2)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Create a game and play some moves
    initial_size = 15
    game = CaroGame(size=initial_size, first_player=Player.X)
    
    # Make several moves
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress and has moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    assert game.current_player() == Player.O  # O's turn now
    
    # Reset the game
    game.reset()
    
    # Verify game is reset to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # X starts again
    assert game.board() == [[None for _ in range(initial_size)] for _ in range(initial_size)]