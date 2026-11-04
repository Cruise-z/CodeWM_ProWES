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
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First, make some moves to progress the game
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    
    # Now the game should be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Try to make a move - this should succeed
    game.move(7, 4)  # O
    
    # Now finish the game with a win
    game.move(7, 3)  # X - wins
    
    # Game should now be won
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 2)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Test occupied cell
    game.move(7, 7)  # X
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # O tries to occupy same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence that leads to X winning horizontally on the ninth move
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins here
    ]
    
    # Play first 8 moves, check no win yet
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Check that the game is still in progress
        assert game.status() == Status.IN_PROGRESS
        # Check that the correct player moved
        if i % 2 == 0:
            assert game.current_player() == Player.O  # Next player should be O
        else:
            assert game.current_player() == Player.X  # Next player should be X
    
    # Make the ninth move that causes X win
    game.move(7, 2)
    
    # Check that X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check that history has 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    
    # Verify the game has progressed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Check that the game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Check that the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None