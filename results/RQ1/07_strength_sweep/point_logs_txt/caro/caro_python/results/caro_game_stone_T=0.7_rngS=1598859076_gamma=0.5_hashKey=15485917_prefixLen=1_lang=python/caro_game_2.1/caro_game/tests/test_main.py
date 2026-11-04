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
    
    # Verify the final player is X (since X wins)
    assert game.current_player() == Player.X
    
    # Verify the board shows the winning position
    board_state = game.board()
    # Check that the winning line (7,3) through (7,7) is filled with X
    for col in range(3, 12):
        assert board_state[7][col] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError takes precedence over other validations."""
    game = CaroGame()
    
    # Make moves until game ends
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)  # This should trigger a win for X
    
    # Now try to make another move, which should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Ensure the game state didn't change after the GameOverError
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test moving to occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Ensure game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move sequence leads to a horizontal X win."""
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact canonical sequence
    moves = [
        (7, 3),  # X plays at (7,3)
        (7, 4),  # O plays at (7,4)
        (7, 5),  # X plays at (7,5)
        (7, 6),  # O plays at (7,6)
        (7, 7),  # X plays at (7,7)
        (7, 8),  # O plays at (7,8)
        (7, 9),  # X plays at (7,9)
        (7, 10), # O plays at (7,10)
        (7, 11), # X plays at (7,11) - this creates a horizontal line of 5 Xs
    ]
    
    # Execute each move in sequence
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that no win happens before the 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # 9th move should trigger a win
            assert game.status() == Status.X_WON
    
    # Verify that the final board state has X in positions 3-7
    board_state = game.board()
    for col in range(3, 12):
        if col == 11:
            assert board_state[7][col] == Player.X  # Last stone in the winning line
        else:
            assert board_state[7][col] == Player.X  # Winning line is Xs


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Play some moves
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)  # This should win for X
    
    # Reset the game
    game.reset()
    
    # Check that the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert len(game.history()) == 0
    
    # Check that winner is reset
    assert game.winner() is None
    
    # Check that status is reset to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that current player is reset to first player (Player.X)
    assert game.current_player() == Player.X
    
    # Check that the first player is maintained
    assert game._first_player == Player.X  # Accessing private attribute for test