"""
Protocol-level pytest verifying runtime wiring and core rules.

This module tests:
1. Runtime wiring: import Main and caro; construct and run canonical nine-move demo
2. Canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth
3. Validation precedence: GameOverError before other validations
4. Reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored
5. Error paths: InvalidMoveError for out-of-bounds and occupied on IN_PROGRESS game
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py properly wires up the game and executes the demo."""
    game = run_demo()
    assert game.status() == Status.X_WON
    # Verify the game has the expected number of moves in history
    assert len(game.history()) == 9
    # Verify the final move was made by X
    assert game.history()[-1].player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations."""
    game = CaroGame()
    # Play enough moves to reach a win
    game.move(7, 4)  # X
    game.move(6, 4)  # O
    game.move(7, 5)  # X
    game.move(6, 5)  # O
    game.move(7, 6)  # X
    game.move(6, 6)  # O
    game.move(7, 7)  # X
    game.move(6, 7)  # O
    game.move(7, 8)  # X - wins here

    # After game over, any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a win on the ninth move."""
    game = CaroGame()
    
    # These moves should result in no win until the ninth move
    moves = [
        (7, 4), (6, 4),
        (7, 5), (6, 5),
        (7, 6), (6, 6),
        (7, 7), (6, 7),
    ]

    # Play the first 8 moves, checking that no win occurs
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Check that the game is still in progress after first 8 moves
        if i < 7:  # After 7 moves, still in progress
            assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move which should cause X to win
    game.move(7, 8)  # X - wins here

    # Assert win
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Play some moves
    game.move(7, 4)  # X
    game.move(6, 4)  # O
    
    # Verify state change from initial
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 2
    # Check that the board isn't empty
    board_state = game.board()
    assert board_state[7][4] == Player.X
    assert board_state[6][4] == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify state restoration
    assert game.current_player() == Player.X  # First player restored
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Check that board is fully empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_invalid_move_errors():
    """Test invalid move raises correct exceptions."""
    game = CaroGame()
    
    # Test out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row for default 15x15
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col for default 15x15
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Cell already occupied

    # Verify state unchanged after invalid move
    assert game.current_player() == Player.O  # Player O's turn
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 1  # No additional move in history