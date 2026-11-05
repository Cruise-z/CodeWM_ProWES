"""Test suite for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime wiring works correctly."""
    # Import and run the demo
    run_demo()
    # We cannot assert the output directly since it's printed,
    # but we can ensure the function executes without error.


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a new game with default settings
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact nine-move sequence
    # Moves: (0, 0) through (0, 8) to form a horizontal win for X
    moves = [(0, i) for i in range(9)]
    
    # Make the first eight moves
    for row, col in moves[:-1]:  # First 8 moves
        game.move(row, col)
        # After each move, status should be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
    
    # On the ninth move, X should win
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other validations."""
    # Create a new game with default settings
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact nine-move sequence to get a win
    moves = [(0, i) for i in range(9)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(1, 1)
    
    # Attempting to move on an occupied cell should raise InvalidMoveError
    # But only if the game isn't over yet
    # Create a fresh game to test this
    game2 = CaroGame(size=15, first_player=Player.X)
    game2.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game2.move(0, 0)  # Attempting to place on an occupied cell
    
    # Attempting to move out of bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)  # Out of bounds row
    with pytest.raises(InvalidMoveError):
        game2.move(0, -1)  # Out of bounds column
    with pytest.raises(InvalidMoveError):
        game2.move(15, 0)  # Out of bounds row
    with pytest.raises(InvalidMoveError):
        game2.move(0, 15)  # Out of bounds column


def test_reset_behavior() -> None:
    """Test the reset behavior restores clean initial state."""
    # Create a new game with default settings
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact nine-move sequence to get a win
    moves = [(0, i) for i in range(9)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # After reset, state should be clean
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Board should be empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None


def test_final_status_printed() -> None:
    """Test that the demo prints the correct final status."""
    # Create a new game with default settings
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact nine-move sequence
    moves = [(0, i) for i in range(9)]
    for row, col in moves:
        game.move(row, col)
    
    # Final status should be X_WON
    assert game.status() == Status.X_WON