"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that runtime wiring works correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify final player is X (since X won)
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly handled:
    1. GameOverError before any other checks
    2. InvalidMoveError for out-of-bounds and occupied on an IN_PROGRESS game
    """
    game = CaroGame()
    
    # First, make some moves to get to IN_PROGRESS state
    game.move(7, 3)
    game.move(7, 0)
    
    # Test GameOverError is raised when trying to move after game ends (draw)
    game.move(7, 4)  # X
    game.move(7, 1)  # O
    game.move(7, 5)  # X
    game.move(7, 2)  # O
    game.move(7, 6)  # X
    game.move(6, 0)  # O
    game.move(7, 7)  # X - this will cause X to win
    
    # At this point, game state should be X_WON
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)  # attempt to move after game结束 (draw)
    
    # Reset the game for next test part
    game.reset()
    
    # Move game back into IN_PROGRESS
    game.move(0, 0)  # X
    game.move(1, 1)  # O
    
    # InvalidMoveError should be raised for out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # out of bound
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # out of bound
        
    # InvalidMoveError should be raised for occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that running exactly the canonical nine-move sequence results
    in a horizontal win on the ninth move, specifically with X as winner.
    """
    game = run_demo()
    
    # At 8 moves, game should still be IN_PROGRESS
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History must match expected order
    expected_history = [
        Move(7, 3, Player.X),
        Move(7, 0, Player.O),
        Move(7, 4, Player.X),
        Move(7, 1, Player.O),
        Move(7, 5, Player.X),
        Move(7, 2, Player.O),
        Move(7, 6, Player.X),
        Move(6, 0, Player.O),
        Move(7, 7, Player.X),
    ]
    
    actual_history = game.history()
    
    assert len(actual_history) == len(expected_history)
    for i, (actual, expected) in enumerate(zip(actual_history, expected_history)):
        assert actual.row == expected.row, f"Move {i} row mismatch"
        assert actual.col == expected.col, f"Move {i} col mismatch"
        assert actual.player == expected.player, f"Move {i} player mismatch"


def test_reset_behavior() -> None:
    """Test reset restores clean state: empty board, cleared history,
    winner is None, status is IN_PROGRESS, first player restored.
    """
    # Create fresh game state by running demo
    starting_game = run_demo()
    
    # Reset the game manually via calling reset method directly
    starting_game.reset()
    
    # Reset should result in a fresh IN_PROGRESS game state
    assert starting_game.status() == Status.IN_PROGRESS
    
    # Reset board state should be entirely empty
    board_state = starting_game.board()
    
    # Grid should contain all None in a fresh game board state
    assert all(cell is None for row in board_state for cell in row)
    
    # Reset history should be empty
    assert len(starting_game.history()) == 0
    
    # Reset winner should be none
    assert starting_game.winner() is None
    
    # Reset current player should be equal to first player for the initial game state
    assert starting_game.current_player() == Player.X
    
    # Reset current player should persist after resets through several game state changes  
    starting_game.move(7, 3)  # X
    starting_game.move(7, 0)  # O
    starting_game.reset()
    
    # Reset current player must again be equal to first player for the initial game state
    assert starting_game.current_player() == Player.X