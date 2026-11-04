"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by X
    assert game.history()[-1].player == Player.X
    
    # Verify board reflects the final state
    board_state = game.board()
    assert board_state[7][0] == Player.X
    assert board_state[7][1] == Player.O
    assert board_state[7][2] == Player.X
    assert board_state[7][3] == Player.O
    assert board_state[7][4] == Player.X
    assert board_state[7][5] == Player.O
    assert board_state[7][6] == Player.X
    assert board_state[7][7] == Player.O
    assert board_state[7][8] == Player.X


def test_validation_precedence() -> None:
    """Test that validation precedence is correct: GameOverError before other checks."""
    game = run_demo()  # This should end in X_WON
    
    # Attempting to move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Create a new game in progress
    new_game = CaroGame(first_player=Player.X)
    
    # Move out of bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        new_game.move(15, 0)
    
    # Move to occupied cell should raise InvalidMoveError
    new_game.move(0, 0)  # First move
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)  # Try to overwrite


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Play the first 8 moves (no win yet)
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7)
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Now play the 9th move that should result in a win
    game.move(7, 8)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to initial state."""
    # Run the canonical demo
    game = run_demo()
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None