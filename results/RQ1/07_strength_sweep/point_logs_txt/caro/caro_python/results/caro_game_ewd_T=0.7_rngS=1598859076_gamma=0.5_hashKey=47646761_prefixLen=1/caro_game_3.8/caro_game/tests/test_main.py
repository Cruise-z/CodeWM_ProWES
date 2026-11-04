"""Automated tests for the Caro game main module and core functionalities."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py can be imported and runs the canonical demo correctly."""
    import Main
    
    # Verify the demo runs without exceptions
    final_game = Main.run_demo()
    
    # Verify the final state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O  # O's turn should be next, but game ended
    assert len(final_game.history()) == 9
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError takes precedence over other validations."""
    game = CaroGame()
    
    # Make a move to get into progress state
    game.move(7, 6)
    
    # Game is in progress, so these should work
    game.move(7, 5)
    
    # Now make the final move that ends the game
    game.move(7, 7)
    
    # Game should be won by X (since X went 7,6 -> 7,7)
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError before any other checks
    with pytest.raises(GameOverError):
        game.move(7, 8)
    
    # Even though (7,8) is in bounds and empty, it shouldn't matter
    # since the game is already over


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds or occupied moves."""
    game = CaroGame()
    
    # Out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 5)  # Row 15 is out of bounds (0-14)
    
    # Out-of-bounds move in column
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Column 15 is out of bounds (0-14)
    
    # Place the first stone
    game.move(7, 6)
    
    # Try to place on an occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence: ninth move wins."""
    game = CaroGame()
    
    moves = [
        (7, 6),  # X places at (7, 6)
        (7, 5),  # O places at (7, 5)
        (7, 7),  # X places at (7, 7)
        (7, 4),  # O places at (7, 4)
        (7, 8),  # X places at (7, 8)
        (7, 3),  # O places at (7, 3)
        (7, 9),  # X places at (7, 9)
        (7, 2),  # O places at (7, 2)
        (7, 10), # X places at (7, 10) - this completes a horizontal line of 5 X pieces and wins the game
    ]
    
    # Execute first eight moves without checking status
    for i, (row, col) in enumerate(moves[:-1]):  # Skip last move for now
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
    
    # Execute the ninth and final move that creates a horizontal win
    game.move(7, 10)
    
    # Game should be won by X due to this move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should have all 9 moves
    assert len(game.history()) == 9
    
    # Verify the final move in history is the win
    final_move = game.history()[-1]
    assert final_move.row == 7 and final_move.col == 10 and final_move.player == Player.X


def test_reset_behavior():
    """Test that reset clears game state properly."""
    game = CaroGame()
    
    # Perform some moves
    game.move(7, 6)
    game.move(7, 5)
    
    # Verify the state has changed
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player is X