"""Automated tests for the Caro game runtime and core behavior.

These tests cover:
- Runtime wiring: import and execution of the canonical demo
- Validation precedence: GameOverError before other checks
- Canonical nine-move horizontal win: no win before ninth, immediate win on ninth
- Reset behavior: restores clean initial state
- Error paths: InvalidMoveError on out-of-bounds/occupied during IN_PROGRESS
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from caro.errors import GameOverError as CaroGameOverError, InvalidMoveError as CaroInvalidMoveError


def test_runtime_wiring():
    """Test that the demo runs correctly and ends with X_WON."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before other validations after game end."""
    game = CaroGame(size=15, first_player=Player.X)
    # Play until game ends in a win for X
    game.move(7, 0)  # Player X
    game.move(8, 0)  # Player O - fills column 0
    game.move(7, 1)  # Player X
    game.move(8, 1)  # Player O - fills column 1
    game.move(7, 2)  # Player X
    game.move(8, 2)  # Player O - fills column 2
    game.move(7, 3)  # Player X
    game.move(8, 3)  # Player O - fills column 3
    game.move(7, 4)  # Player X - horizontal 5-line wins for X!
    
    assert game.status() == Status.X_WON
    
    # Now attempt to make another move - this should raise GameOverError
    with pytest.raises(CaroGameOverError):
        game.move(7, 5)

    # Try to make a move outside the grid
    with pytest.raises(CaroInvalidMoveError):
        game.move(-1, 0)  # Invalid row


def test_canonical_nine_move_horizontal_win():
    """Test the specific canonical scenario results in a win on the ninth move."""
    game = CaroGame(size=15, first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0

    # Play through 8 moves, ensuring no win:
    game.move(7, 0)  # Player X
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.move(8, 0)  # Player O - fills column 0
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    game.move(7, 1)  # Player X
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.move(8, 1)  # Player O - fills column 1
    assert len(game.history()) == 4
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    game.move(7, 2)  # Player X
    assert len(game.history()) == 5
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.move(8, 2)  # Player O - fills column 2
    assert len(game.history()) == 6
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    game.move(7, 3)  # Player X
    assert len(game.history()) == 7
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.move(8, 3)  # Player O - fills column 3
    assert len(game.history()) == 8
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    # Ninth and final move: Player X wins horizontally with (7,4)
    game.move(7, 4)  # Player X - wins!
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() is Player.X

    expected_history_moves = [
        Move(7, 0, Player.X),
        Move(8, 0, Player.O),
        Move(7, 1, Player.X),
        Move(8, 1, Player.O),
        Move(7, 2, Player.X),
        Move(8, 2, Player.O),
        Move(7, 3, Player.X),
        Move(8, 3, Player.O),
        Move(7, 4, Player.X)]
        
    assert game.history() == expected_history_moves
 

def test_reset_behavior():
    """Test the behavior of the reset() method."""
    game = CaroGame(size=15, first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() is Player.X

    # Perform a few moves:
    game.move(7, 0)  # Player X
    game.move(8, 0)  # Player O - fills column 0
    game.move(7, 1)  # Player X
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() is Player.O

    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() is Player.X
    
    # Check board and that no cells are filled:
    matrix = game.board()
    assert all(all(cell is None for cell in row) for row in matrix)

    assert matrix == [[None] * 15 for _ in range(15)]


def test_invalid_move_scenarios():
    """Test various error conditions that raise InvalidMoveError."""
    game = CaroGame(size=15, first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0

    # Place a stone at a valid position:
    game.move(7, 0)  # Player X
    assert len(game.history()) == 1

    # Try to place on the already occupied cell:
    with pytest.raises(CaroInvalidMoveError):
        game.move(7, 0)  # Should fail because cell (7, 0) already occupied
        
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() is Player.O

    # Try to place outside the grid (negative index):
    with pytest.raises(CaroInvalidMoveError):
        game.move(-1, 0)  # Invalid row index
          
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() is Player.O

    # Try to place outside the grid (positive index too large):
    with pytest.raises(CaroInvalidMoveError):
        game.move(15, 0)  # Invalid row index - too large
        
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() is Player.O