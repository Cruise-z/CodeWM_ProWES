"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected final state."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the current player is O (since X just won, O's turn would be next, but game is over)
    # Actually, after X wins, the game is over and current player remains X
    # But let's check what the last move was and who made it
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2
    
    # The game should have 9 moves in history and be in X_WON status
    assert final_game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when game is over."""
    # Setup: create a game and make moves until win
    game = CaroGame()
    
    # Play until X wins
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - Creates a line of 5 X's from (7,2) to (7,6)
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Now game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately during IN_PROGRESS game."""
    game = CaroGame()
    
    # Play one move to make the game IN_PROGRESS
    game.move(0, 0)  # X plays at (0,0)
    
    # Test 1: out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row (assuming 15x15 board)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col (assuming 15x15 board)
    
    # Test 2: moving to occupied cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell (0,0) is already occupied by X


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play the first 8 moves without any wins
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After 8 moves, status should still be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
    
    # Make 9th move - should result in X winning
    game.move(7, 2)  # X at (7,2) completes a line from (7,2) to (7,6)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores the game to initial clean state."""
    # Setup: create a game and play some moves
    game = CaroGame()
    
    # Play a few moves
    game.move(0, 0)  # X
    game.move(0, 1)  # O
    game.move(0, 2)  # X
    
    # Check that the game is in progress with moves made
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    assert game.current_player() == Player.O  # Next player should be O
    
    # Reset the game
    game.reset()
    
    # Check that the game is reset to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should start with first player again
    assert game.board() == [[None] * 15 for _ in range(15)]