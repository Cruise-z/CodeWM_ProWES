"""
Tests for the Caro game's Main.py module and its canonical九-move demonstration.

This file verifies the runtime wiring, core game behaviors, and
validation priorities as specified in the design document.
"""
import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_run_demo_returns_correct_final_state() -> None:
    """Test that run_demo() correctly executes nine moves and ends with X_WON."""
    # Act
    final_game = run_demo()
    
    # Assert
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    # Verify final board has X at positions 0,0 through 0,8
    board = final_game.board()
    for col in range(9):
        assert board[0][col] == Player.X
    # Verify rest of board is empty except for the 9 moves
    for row in range(1, 15):
        for col in range(15):
            if (row, col) not in [(0, i) for i in range(9)]:
                assert board[row][col] is None


def test_validation_precedence_GameOverError_before_other_checks() -> None:
    """Test that GameOverError is raised before any other validation checks on finished game."""
    # Arrange
    game = run_demo()  # Ends with X_WON
    
    # Act & Assert
    with pytest.raises(GameOverError):
        game.move(1, 1)


def test_validation_precedence_InvalidMoveError_out_of_bounds() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds move on an IN_PROGRESS game.""" 
    # Arrange
    game = CaroGame()
    
    # Act & Assert
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds col
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds col
        
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert not game.history()


def test_validation_precedence_InvalidMoveError_on_occupied_cell() -> None:
    """Test that InvalidMoveError is properly raised for occupied cell on an IN_PROGRESS game.""" 
    # Arrange
    game = CaroGame()
    
    # Act & Assert
    # Player X starts
    game.move(0, 0)  # Valid: first move
    with pytest.raises(InvalidMoveError):  # Try to overwrite
        game.move(0, 0)
        
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.board()[0][0] == Player.X
    assert not game.board()[0][1]  # Next cell should remain unoccupied
    

def test_canonical_horizontal_win_occurs_on_ninth_move() -> None:
    """Test that a horizontal win occurs exactly on the 9th move of canonical sequence.""" 
    # Arrange
    game = CaroGame()
    
    # The sequence where X gets 5 in row 0
    canonical_moves = [
        (0, 0),  # X
        (0, 1),  # O
        (0, 2),  # X
        (0, 3),  # O
        (0, 4),  # X
        (0, 5),  # O
        (0, 6),  # X
        (0, 7),  # O
        (0, 8),  # X - should create 5-in-a-row
    ]
        
    # Act & Assert
    # Check game state progresses as expected through first 8 moves
    for idx, (row, col) in enumerate(canonical_moves[0:8]):
        # Verify game isn't won yet
        assert game.status() == Status.IN_PROGRESS
        assert not game.winner()
        
        # Apply moves
        if idx % 2 == 0:  # X's turn
            assert game.current_player() == Player.X
        else:  # O's turn
            assert game.current_player() == Player.O
        
        # Apply a move
        game.move(row, col)
        
    # Final 9th move - should cause a win
    assert game.status() == Status.IN_PROGRESS
    # Apply 9th move - this should cause the win
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    # Check last move in history was X's 9th move
    assert game.history()[-1].player == Player.X
    assert (game.history()[-1].row, game.history()[-1].col) == (0, 8)


def test_game_reset_returns_initial_state() -> None:
    """Test that reset() returns game object to initial clean state.""" 
    # Arrange
    original_game = run_demo()  # Ends with X_WON
    
    # Act
    original_game.reset()
    
    # Assert
    # Board state should be clean
    initial_board = original_game.board()
    for row in range(15):
        for col in range(15):
            assert initial_board[row][col] is None
    
    # Verify game state matches initialized
    assert original_game.status() == Status.IN_PROGRESS
    assert not original_game.winner()
    assert len(original_game.history()) == 0
    assert original_game.current_player() == Player.X
    # Check we still have 15x15 grid
    assert isinstance(original_game.board(), list)
    assert len(original_game.board()) == 15
    assert all(len(row) == 15 for row in original_game.board())


def test_import_structure_valid() -> None:
    """Test that all required imports work as expected."""
    # These imports must not raise ImportErrors
    from Main import run_demo
    from caro import CaroGame, Player, Status, Move
    from caro.errors import InvalidMoveError, GameOverError
    # Verify we're testing the correct components
    assert hasattr(run_demo, '__call__')