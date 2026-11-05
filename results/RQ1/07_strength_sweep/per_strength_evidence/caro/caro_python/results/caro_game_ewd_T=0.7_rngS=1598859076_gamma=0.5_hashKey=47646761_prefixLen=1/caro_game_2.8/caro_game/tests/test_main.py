"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() executes correctly and returns a terminal game."""
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has exactly 9 moves in history
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 10


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a winning state
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over, so attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied moves."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Assuming 15x15 board
    
    # Test occupied cell move
    game.move(7, 6)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Trying to occupy the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that results in a horizontal win for X on the 9th move
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    # Verify no win before 9th move
    for i, (row, col) in enumerate(moves[:-1]):  # All but last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Execute the 9th move that creates the win
    game.move(7, 10)
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset() restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    moves = [
        (7, 6), (6, 6), (7, 7)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has progressed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None