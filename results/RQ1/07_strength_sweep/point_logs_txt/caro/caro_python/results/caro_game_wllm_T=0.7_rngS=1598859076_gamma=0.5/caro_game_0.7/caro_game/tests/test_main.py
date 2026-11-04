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
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to end the game (horizontal win for X)
    moves_to_win = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins horizontally
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Out-of-bounds move should raise InvalidMoveError even when game is over
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Occupied cell move should raise InvalidMoveError even when game is over
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence that results in horizontal win on ninth move (X)
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins horizontally
    ]
    
    # Check each move leads to expected state
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Before ninth move, game should still be in progress
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # Ninth move should result in X winning
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the game state
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Should be O's turn
    
    # Reset the game
    game.reset()
    
    # After reset, game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None