"""Tests for the Caro game main demonstration and core functionality.

This module verifies the runtime wiring, validation precedence,
canonical win behavior, reset functionality, and error handling
of the Caro game implementation through protocol-level tests.
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify the final status is X_WON as expected from the nine-move horizontal win
    assert final_game.status() == Status.X_WON
    
    # Verify the board reflects the moves
    board_state = final_game.board()
    assert board_state[7][0] == Player.X  # First move
    assert board_state[7][1] == Player.X  # Third move
    assert board_state[7][2] == Player.X  # Fifth move
    assert board_state[7][3] == Player.X  # Seventh move
    assert board_state[7][4] == Player.X  # Ninth move (winning move)
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make 9 moves to create a win
    moves = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3), (7, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # After win, attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if the move would otherwise be valid, GameOverError takes precedence
    # The board and history are unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds (row = -1, col = 0)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to move out-of-bounds (row = 15, col = 0) on a 15x15 board
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to move out-of-bounds (row = 0, col = -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Try to move out-of-bounds (row = 0, col = 15) on a 15x15 board
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Try to move into an occupied cell
    game.move(0, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell again


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that leads to a horizontal win on the 9th move
    moves = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3), (7, 4)]
    
    # Play first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # All except the last one
        game.move(row, col)
        
        # Check game remains in progress
        assert game.status() == Status.IN_PROGRESS
        # Check current player alternates correctly
        expected_player = Player.X if i % 2 == 0 else Player.O
        assert game.current_player() == expected_player
        
    # Play 9th move that causes horizontal win
    game.move(*moves[-1])  # Last move (7,4) to complete 5-in-a-row
    
    # Verify win occurs after the 9th move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history is correct
    assert len(game.history()) == 9
    assert game.history()[-1].row == 7
    assert game.history()[-1].col == 4
    assert game.history()[-1].player == Player.X
    

def test_reset_behavior() -> None:
    """Test that the reset method correctly restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to modify game state
    moves = [(7, 0), (6, 0), (7, 1)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify state is modified
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # After X, O plays next
    
    # Reset the game
    game.reset()
    
    # Verify the board is cleared
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
            
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify the current player is restored to first player
    assert game.current_player() == Player.X
    
    # Verify the winner is None
    assert game.winner() is None


def test_game_over_error_raised_after_win() -> None:
    """Ensure GameOverError is raised immediately after game ends with a win."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves leading to win
    moves = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3), (7, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # After win, no further moves allowed
    assert game.status() == Status.X_WON
    
    # Trying to move should result in GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # The game state remains unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X