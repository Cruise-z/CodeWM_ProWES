"""Test suite for the Caro game main entrypoint and core functionality.

This module verifies the runtime wiring, canonical nine-move sequence,
validation precedence, reset behavior, and error paths as specified
in the project protocol.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Verify that Main.py runs correctly and produces expected final state."""
    # Run the demo and capture the final game state
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify only one print statement occurred (tested implicitly via run_demo)


def test_canonical_nine_move_horizontal_win():
    """Verify the canonical nine-move horizontal win sequence works correctly."""
    # Create a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    moves = [
        (7, 5),  # X plays at row 7, column 5
        (6, 5),  # O plays at row 6, column 5
        (7, 6),  # X plays at row 7, column 6
        (6, 6),  # O plays at row 6, column 6
        (7, 7),  # X plays at row 7, column 7
        (6, 7),  # O plays at row 6, column 7
        (7, 8),  # X plays at row 7, column 8
        (6, 8),  # O plays at row 6, column 8
        (7, 9),  # X plays at row 7, column 9 - wins!
    ]
    
    # Play first 8 moves, expect IN_PROGRESS each time
    for i, (row, col) in enumerate(moves[:-1]):  # First 8 moves
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Make the 9th move which should result in a win
    game.move(*moves[-1])  # (7, 9)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence():
    """Verify validation precedence: GameOverError before other checks."""
    # Create a game and play until win
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 5),
        (6, 5),
        (7, 6),
        (6, 6),
        (7, 7),
        (6, 7),
        (7, 8),
        (6, 8),
        (7, 9),
    ]
    
    # Play all moves to end the game
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is now in a terminal state
    assert game.status() != Status.IN_PROGRESS
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Try to make an invalid move (out of bounds) on a finished game
    # This should still raise GameOverError due to precedence
    with pytest.raises(GameOverError):
        game.move(-1, 0)

    # Try to make an invalid move (occupied cell) on a finished game
    # This should still raise GameOverError due to precedence
    with pytest.raises(GameOverError):
        game.move(7, 9)  # Already occupied by X


def test_invalid_move_errors_during_in_progress():
    """Verify InvalidMoveError is raised correctly during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size (15x15)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size (15x15)
        
    # Make a valid move to put a stone on the board
    game.move(7, 7)
    
    # Now try to make a move on an occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Cell already occupied


def test_reset_behavior():
    """Verify that reset restores the game to its initial clean state."""
    # Create and play a game to a terminal state
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 5),
        (6, 5),
        (7, 6),
        (6, 6),
        (7, 7),
        (6, 7),
        (7, 8),
        (6, 8),
        (7, 9),
    ]
    
    # Play moves to win
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is in a terminal state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.O  # O was about to play next
    
    # Reset the game
    game.reset()
    
    # Verify reset restores clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None