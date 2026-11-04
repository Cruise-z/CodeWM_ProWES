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
    
    # Verify the last move was made by Player X
    assert game.history()[-1].player == Player.X
    
    # Verify the board shows a win for X
    board_state = game.board()
    # Check that the winning position is occupied by X
    winning_row, winning_col = 7, 8
    assert board_state[winning_row][winning_col] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to create a win for X
    game.move(7, 4)
    game.move(8, 4)
    game.move(7, 5)
    game.move(8, 5)
    game.move(7, 6)
    game.move(8, 6)
    game.move(7, 7)
    game.move(8, 7)
    game.move(7, 8)  # This should result in X winning
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even out-of-bounds moves should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(20, 20)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence that leads to X win on the ninth move
    moves = [
        (7, 4), (8, 4),  # O plays below X
        (7, 5), (8, 5),  # O plays below X
        (7, 6), (8, 6),  # O plays below X
        (7, 7), (8, 7),  # O plays below X
        (7, 8),          # X wins here
    ]
    
    # Play first 8 moves - no win should occur
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the ninth move - this should result in a win for X
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make a few moves
    game.move(7, 4)
    game.move(8, 4)
    game.move(7, 5)
    
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for various invalid conditions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Test occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied
    
    # Test that after a win, InvalidMoveError is NOT raised for valid moves
    # (this is to make sure we don't change error semantics)
    # We know the previous move made X win in a horizontal line, 
    # but let's make sure the test is robust by creating a simple win scenario
    game2 = CaroGame(first_player=Player.X)
    game2.move(0, 0)
    game2.move(1, 1)
    game2.move(0, 1)
    game2.move(1, 2)
    game2.move(0, 2)
    game2.move(1, 3)
    game2.move(0, 3)
    game2.move(1, 4)
    game2.move(0, 4)  # This should win for X
    # Now game is over, so any further move raises GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game2.move(2, 2)