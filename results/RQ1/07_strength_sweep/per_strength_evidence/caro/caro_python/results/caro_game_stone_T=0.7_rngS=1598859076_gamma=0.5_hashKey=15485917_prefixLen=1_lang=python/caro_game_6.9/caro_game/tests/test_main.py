""" Automated tests for the Caro game runtime and core behavior.

This file tests:
- Basic runtime wiring
- Validation precedence
- Canonical nine-move horizontal win
- Reset behavior
- Error paths
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import main


def test_runtime_wiring_and_canonical_win() -> None:
    """Test runtime wiring: import CaroGame, run canonical moves, check result."""

    # Execute canonical moves and check result
    game = CaroGame(size=15, first_player=Player.X)
    canonical_moves = [
        (7, 4), (8, 4), (7, 3), (8, 3), (7, 5),
        (8, 5), (7, 6), (8, 6), (7, 7)
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
        
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other validation checks."""

    game = CaroGame(size=15, first_player=Player.X)
    canonical_moves = [
        (7, 4), (8, 4), (7, 3), (8, 3), (7, 5),
        (8, 5), (7, 6), (8, 6), (7, 7)
    ]
    
    # Play canonical moves until game ends
    for row, col in canonical_moves:
        game.move(row, col)
        
    assert game.status() == Status.X_WON
    
    # Try to make another move - this should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 8)
        
    # Ensure game state unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_out_of_bounds() -> None:
    """Test invalid move raises InvalidMoveError for out-of-bounds."""

    game = CaroGame(size=15, first_player=Player.X)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row


def test_invalid_move_occupied_cell() -> None:
    """Test invalid move raises InvalidMoveError for occupied cell."""

    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 4)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 4)  # Try to occupy same cell twice


def test_canonical_win_on_ninth_move() -> None:
    """Test the nine-move horizontal sequence triggers a win on the ninth move."""

    game = CaroGame(size=15, first_player=Player.X)
    canonical_moves = [
        (7, 4), (8, 4), (7, 3), (8, 3), (7, 5),
        (8, 5), (7, 6), (8, 6)
    ]
    
    # Play eight moves, check no win yet
    for i, (row, col) in enumerate(canonical_moves):
        game.move(row, col)
        # Game shouldn't be won after 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        
    # Ninth and final move - this causes win
    game.move(7, 7)
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
 

def test_reset_behavior() -> None:
    """Test the reset functionality restores clean initial game state."""

    game = CaroGame(size=15, first_player=Player.X)
    canonical_moves = [
        (7, 4), (8, 4), (7, 3), (8, 3), (7, 5),
        (8, 5), (7, 6), (8, 6), (7, 7)
    ]
    
    # Play canonical moves causing win
    for row, col in canonical_moves:
        game.move(row, col)
        
    # Check win state
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    # Now reset
    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    # Check board is fully cleared
    matrix = game.board()
    for row in matrix:
        for cell in row:
            assert cell is None


def test_run_demo_function_exists() -> None:
    """Test the demo execution path works without errors."""

    # This is a simple existence test because main() is hard-to-test in isolation
    try:
        import io
        import contextlib
        
        f = io.StringIO()
        with contextlib.redirect_stdout(f):
            main()
        
        output = f.getvalue().strip()  
        assert output == 'Status: X_WON', "Expected 'Status: X_WON', but got: {0!r}".format(output)
    except Exception as e:
        pytest.fail(f"Run demo failed with error: {e}")