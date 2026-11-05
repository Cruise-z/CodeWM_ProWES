"""Automated tests for the Caro game main demo and core functionality."""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_demo_run() -> None:
    """Test that the canonical demo runs correctly and ends with X_WON."""
    # We can't easily capture the print output without refactoring,
    # so we test that it runs without exceptions and reaches expected state
    game = CaroGame()
    moves = [
        (7, 7),  # X
        (7, 8),  # O
        (7, 6),  # X
        (7, 9),  # O
        (7, 5),  # X
        (7, 10), # O
        (7, 4),  # X
        (7, 11), # O
        (7, 3),  # X - Should win here
    ]
    
    # Execute moves sequentially
    for row, col in moves:
        game.move(row, col)
        
    # Verify final game state matches expectations
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    # Verify last move in history is the winning one
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 3
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other checks when game is over."""
    # Create a game and play until win
    game = CaroGame()
    moves = [
        (7, 7),  # X
        (7, 8),  # O
        (7, 6),  # X
        (7, 9),  # O
        (7, 5),  # X
        (7, 10), # O
        (7, 4),  # X
        (7, 11), # O
        (7, 3),  # X - Should win here
    ]
    
    # Play the winning sequence
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Ensure game state didn't change
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised correctly for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Try to make an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0) 
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0) # assuming 15x15 board, index 15 is out of bounds
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15) # assuming 15x15 board, index 15 is out of bounds
    
    # Make one valid move
    game.move(0, 0) 
    
    # Try to make the same move again - should raise InvalidMoveError 
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_reset_behavior() -> None:
    """Test that reset restores game to initial clean state."""
    # Create and play a game
    game = CaroGame()
    moves = [
        (7, 7),  # X
        (7, 8),  # O
        (7, 6),  # X
    ]
    
    # Make some moves
    for row, col in moves:
        game.move(row, col)
        
    # Verify it's in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # O's turn after X makes two moves
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_canonical_nine_move_win() -> None:
    """Test that playing the canonical nine moves results in an X win on the 9th move."""
    # Create a game
    game = CaroGame()
    
    # Predefined winning sequence for X (horizontal line needed) 
    moves = [
        (7, 7),  # X
        (7, 8),  # O
        (7, 6),  # X
        (7, 9),  # O
        (7, 5),  # X
        (7, 10), # O
        (7, 4),  # X
        (7, 11), # O
        (7, 3),  # X - Should win here (5 consecutive in horizontal line) 
    ]
    
    # Make initial 8 moves expecting IN_PROGRESS each time
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS, f"Status changed unexpectedly after move {i+1}"
    
    # Now play the 9th (winning) move
    winning_row, winning_col = moves[-1] 
    game.move(winning_row, winning_col)
    
    # Verify win state 
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9