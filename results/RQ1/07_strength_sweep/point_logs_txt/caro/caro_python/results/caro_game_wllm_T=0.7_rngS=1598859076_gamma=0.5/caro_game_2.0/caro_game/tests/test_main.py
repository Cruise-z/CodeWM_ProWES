"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Import and run the demo function from Main.py
    final_game = run_demo()
    
    # Verify the final status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board reflects the moves made
    board_state = final_game.board()
    # Check that the winning line (row 7, cols 4-8) is occupied by Player.X
    for col in range(4, 9):
        assert board_state[7][col] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play it to completion
    game = CaroGame(first_player=Player.X)
    
    # Play the canonical sequence that leads to X win on move 9
    moves = [
        (7, 4), (6, 4), (7, 5), (6, 5), (7, 6), 
        (6, 6), (7, 7), (6, 7), (7, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify the game state hasn't changed
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately for various invalid moves."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (column too high)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(0, 0)  # Make a valid move first
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to the same cell
    
    # Verify the game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should have switched to Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the specific canonical nine-move sequence that results in a horizontal win."""
    # This test replicates the exact scenario described in run_demo
    game = CaroGame(first_player=Player.X)
    
    # The exact moves from the canonical sequence
    moves = [
        (7, 4), (6, 4), (7, 5), (6, 5), (7, 6), 
        (6, 6), (7, 7), (6, 7), (7, 8)
    ]
    
    # Play the first 8 moves - none should cause a win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # The current player should be O (since X started and O plays second)
        assert game.current_player() == Player.O
    
    # Play the 9th move - should result in a win for X
    game.move(7, 8)  # This completes a horizontal line for X
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Check that the history has 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that the reset method properly restores the game to initial state."""
    # Create a game and play some moves
    game = CaroGame(first_player=Player.X)
    
    # Play the canonical sequence that leads to X win
    moves = [
        (7, 4), (6, 4), (7, 5), (6, 5), (7, 6), 
        (6, 6), (7, 7), (6, 7), (7, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is in a finished state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Verify the reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify that we can make a move after reset
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Player O's turn now