"""Automated tests verifying the Caro game runtime wiring and core behaviors."""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected state."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify all moves were made by Player.X
    for move in final_game.history():
        assert move.player == Player.X
    
    # Verify the moves are in the correct positions (horizontal line)
    expected_positions = [(0, i) for i in range(9)]
    actual_positions = [(move.row, move.col) for move in final_game.history()]
    assert actual_positions == expected_positions


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state
    for i in range(5):
        game.move(0, i)
    
    # Verify game is won by X
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 5


def test_invalid_move_errors():
    """Test InvalidMoveError for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Try to move to occupied cell
    game.move(0, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell
    
    # Verify game state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves, should not result in a win
    for i in range(8):
        game.move(0, i)
        assert game.status() == Status.IN_PROGRESS
    
    # The 9th move should result in a win for Player.X
    game.move(0, 8)
    assert game.status() == Status.X_WON
    
    # Verify the win happened at the correct position
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves
    for i in range(5):
        game.move(0, i)
    
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    
    # Reset the game
    game.reset()
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game state is back to initial
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X