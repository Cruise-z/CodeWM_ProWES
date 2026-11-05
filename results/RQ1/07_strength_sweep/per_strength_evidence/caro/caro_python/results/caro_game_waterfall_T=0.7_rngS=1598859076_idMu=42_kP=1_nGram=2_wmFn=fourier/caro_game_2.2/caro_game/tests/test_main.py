"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the demo and verify it returns a game in X_WON state
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedenceGameOverError() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves until game ends
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - win
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedenceInvalidMoveError_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move outside the board boundaries - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedenceInvalidMoveError_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Make first move successfully
    game.move(7, 6)
    assert game.current_player() == Player.O
    
    # Trying to move to same position should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in X winning on the ninth move."""
    # Create a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Make first eight moves without a win
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
    ]
    for row, col in moves:
        game.move(row, col)
        # Verify game continues in progress after each move
        assert game.status() == Status.IN_PROGRESS
        # Verify correct player is active
        if len(game.history()) % 2 == 1:  # X's turn
            assert game.current_player() == Player.X
        else:  # O's turn
            assert game.current_player() == Player.O
    
    # Make the ninth move that should cause X to win
    game.move(7, 10)  # X places at (7,10) - This completes a line of 5 for X and wins
    
    # Verify game ended with X winning
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify move history
    expected_history = [
        Move(7, 6, Player.X),
        Move(7, 5, Player.O),
        Move(7, 7, Player.X),
        Move(7, 4, Player.O),
        Move(7, 8, Player.X),
        Move(7, 3, Player.O),
        Move(7, 9, Player.X),
        Move(7, 2, Player.O),
        Move(7, 10, Player.X),
    ]
    actual_history = game.history()
    assert len(actual_history) == len(expected_history)
    for i, (expected, actual) in enumerate(zip(expected_history, actual_history)):
        assert actual.row == expected.row
        assert actual.col == expected.col
        assert actual.player == expected.player


def test_reset_behavior() -> None:
    """Test that reset() properly restores initial game state."""
    # Setup game with moves that would change state
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state has changed from initial
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify game state is back to initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None