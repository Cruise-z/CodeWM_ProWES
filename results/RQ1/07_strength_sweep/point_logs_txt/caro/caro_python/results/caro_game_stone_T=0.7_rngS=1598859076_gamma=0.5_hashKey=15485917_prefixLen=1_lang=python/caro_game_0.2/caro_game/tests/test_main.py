"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game through
protocol-level tests that ensure runtime wiring, core rules, and
error handling work as expected.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the demo
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the current player is O (since X won on the last move)
    assert game.current_player() == Player.O
    
    # Verify winner is X
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play until win
    game = CaroGame(first_player=Player.X)
    
    # Play moves leading to X win
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2), (1, 2), (0, 3), (1, 3), (0, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Test invalid moves during IN_PROGRESS game
    # Create fresh game
    game2 = CaroGame(first_player=Player.X)
    
    # Try to make move outside bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game2.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game2.move(0, 15)
        
    # Fill a cell and try to move there - should raise InvalidMoveError
    game2.move(0, 0)  # First move should succeed
    with pytest.raises(InvalidMoveError):
        game2.move(0, 0)  # Try to move to occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a new game
    game = CaroGame(first_player=Player.X)
    
    # Play the first 8 moves
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2), (1, 2), (0, 3), (1, 3)]
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # Winner should still be None
        assert game.winner() is None
    
    # Make the ninth move - should cause X to win
    game.move(0, 4)  # This completes a horizontal line of 5 X's
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain exactly 9 moves
    assert len(game.history()) == 9
    
    # Current player should be O since X won on the last move
    assert game.current_player() == Player.O


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    # Create a game and play some moves
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change state
    moves = [(0, 0), (1, 0), (0, 1)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Should be O's turn after two X moves
    
    # Reset the game
    game.reset()
    
    # Verify everything is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should revert to first player
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None