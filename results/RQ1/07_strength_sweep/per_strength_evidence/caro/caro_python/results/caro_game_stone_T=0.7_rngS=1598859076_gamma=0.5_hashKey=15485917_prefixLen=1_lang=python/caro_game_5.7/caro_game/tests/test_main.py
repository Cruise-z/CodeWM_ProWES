"""Automated tests for the Caro game runtime and core functionalities."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the demo runs correctly and ends with X_WON."""
    final_game = run_demo()
    
    # Ensure the final game status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Check that the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Validate the specific moves in the history
    expected_moves = [
        (7, 3, Player.X),
        (7, 4, Player.O),
        (7, 5, Player.X),
        (7, 6, Player.O),
        (7, 7, Player.X),
        (7, 8, Player.O),
        (7, 9, Player.X),
        (7, 10, Player.O),
        (7, 11, Player.X),
    ]
    
    for i, (row, col, player) in enumerate(expected_moves):
        move = final_game.history()[i]
        assert move.row == row
        assert move.col == col
        assert move.player == player
        
    # Ensure the winner is Player.X
    assert final_game.winner() == Player.X
    
    # Ensure the current player is Player.O (next player in the sequence)
    assert final_game.current_player() == Player.O


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame()
    
    # First, make a valid move
    game.move(7, 7)
    
    # Now, make another valid move
    game.move(7, 6)
    
    # Try to make a move when game is already over (should raise GameOverError)
    with pytest.raises(GameOverError):
        game.move(7, 5)
        
    # Ensure that the state did not change after the error
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Try to make a move outside the board (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Place a stone at (7, 7)
    game.move(7, 7)
    
    # Try to place on the already occupied cell (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
        
    # Ensure the state did not change
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win_sequence() -> None:
    """Test the exact canonical nine-move horizontal win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Move coordinates for the horizontal winning sequence
    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11), # Player X - this move causes win
    ]
    
    # Play through the first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        
        # Check intermediate states
        if i < 4:  # Before win
            assert game.status() == Status.IN_PROGRESS
        else:  # From 5th move onwards, game still in progress
            assert game.status() == Status.IN_PROGRESS
            
        expected_history_length = i + 1
        assert len(game.history()) == expected_history_length
    
    # Now make the winning move
    game.move(7, 11)
    
    # Check final game state
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check final board state
    board_snapshot = game.board()
    assert board_snapshot[7][11] == Player.X  # Winning position
    assert board_snapshot[7][3] == Player.X   # First stone
    assert board_snapshot[7][7] == Player.X   # Middle of the winning line


def test_reset_behavior() -> None:
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform a sequence of moves
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)  # This should make X win
    
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    game.reset()
    
    # Check that reset correctly restored state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should reset to first player
    assert game._board is not None  # Internal board should be reset
    
    # Check board state is clean
    board_snapshot = game.board()
    for row in range(len(board_snapshot)):
        for col in range(len(board_snapshot[row])):
            assert board_snapshot[row][col] is None
    
    # Try to make a move after reset
    game.move(7, 7)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS