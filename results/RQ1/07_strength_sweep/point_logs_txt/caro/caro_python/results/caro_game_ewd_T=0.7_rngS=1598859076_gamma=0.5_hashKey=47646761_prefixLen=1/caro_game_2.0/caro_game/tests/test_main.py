"""Automated tests for the Caro game main module and core functionality."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns a terminal game."""
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    assert board_state[0][4] == Player.X  # X wins at (0, 4)
    assert board_state[0][3] == Player.X  # X at (0, 3)
    assert board_state[0][2] == Player.X  # X at (0, 2)
    assert board_state[0][1] == Player.X  # X at (0, 1)
    assert board_state[0][0] == Player.X  # X at (0, 0)


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a winning state for X
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    game.move(1, 1)  # O
    game.move(0, 2)  # X
    game.move(1, 2)  # O
    game.move(0, 3)  # X
    game.move(1, 3)  # O
    game.move(0, 4)  # X wins
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Game state should remain unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied moves."""
    game = CaroGame()
    
    # Out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Place a stone first
    game.move(0, 0)  # X at (0, 0)
    
    # Try to place on occupied cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Already occupied
    
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Execute the exact canonical sequence
    moves = [
        (0, 0),  # X at (0, 0)
        (1, 0),  # O at (1, 0)
        (0, 1),  # X at (0, 1)
        (1, 1),  # O at (1, 1)
        (0, 2),  # X at (0, 2)
        (1, 2),  # O at (1, 2)
        (0, 3),  # X at (0, 3)
        (1, 3),  # O at (1, 3)
        (0, 4),  # X wins at (0, 4)
    ]
    
    # Execute first eight moves
    for i, (row, col) in enumerate(moves[:-1]):  # All but last move
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
    
    # Execute the ninth move that causes a win
    game.move(0, 4)  # X wins
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the winning sequence is correctly placed
    board_state = game.board()
    for i in range(5):
        assert board_state[0][i] == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Perform some moves
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    
    # Verify game has moved
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should start with first player
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None