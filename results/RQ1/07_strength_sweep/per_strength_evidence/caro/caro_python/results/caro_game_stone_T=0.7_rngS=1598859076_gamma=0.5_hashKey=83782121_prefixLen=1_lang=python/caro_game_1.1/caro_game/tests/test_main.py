"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Run the demo
    final_game = run_demo()
    
    # Verify the game state is as expected after nine moves
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O  # Next player should be O
    assert len(final_game.history()) == 9
    
    # Verify the board has the correct pattern
    board_state = final_game.board()
    # Check that the winning line is properly placed
    for col in range(1, 6):  # Columns 1 through 5 (0-indexed)
        assert board_state[7][col] == Player.X
    # Check that the rest of the board is mostly empty
    for row in range(15):
        for col in range(15):
            if row != 7 or col < 1 or col > 5:
                assert board_state[row][col] is None


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Play until game ends
    moves = [
        (7, 5), (7, 6), 
        (7, 4), (7, 7), 
        (7, 3), (7, 8), 
        (7, 2), (7, 9), 
        (7, 1)  # This should result in a win for X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Try to make a move on an occupied cell - should raise InvalidMoveError
    # But since game is over, GameOverError should be raised first
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # These moves are designed to create a horizontal line of 5 X's on the 9th move
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - creates horizontal win
    ]
    
    # Play the first 8 moves, checking that no win occurs
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # After each of these moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # The 9th move should result in a win
    game.move(moves[-1][0], moves[-1][1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history has all 9 moves
    assert len(game.history()) == 9
    
    # Check last move in history
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 1
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Play some moves to change the state
    moves = [
        (7, 5), (7, 6), 
        (7, 4), (7, 7)
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Verify game has changed state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 4
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in range(15):
        for col in range(15):
            assert board_state[row][col] is None


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Play a move to get to a known state
    game.move(7, 7)
    
    # Test occupied cell move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
        
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_game_over_error_before_validation() -> None:
    """Test that GameOverError is raised before any other validation checks when game is over."""
    game = CaroGame()
    
    # Complete a win condition (horizontal line of 5 for X)
    win_moves = [
        (7, 5), (7, 6), 
        (7, 4), (7, 7), 
        (7, 3), (7, 8), 
        (7, 2), (7, 9), 
        (7, 1)
    ]
    
    for row, col in win_moves:
        game.move(row, col)
        
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError regardless of validity
    with pytest.raises(GameOverError):
        game.move(0, 0)  # Even though (0,0) is valid, GameOverError takes priority
    
    # Try to make a move on an occupied cell - should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 1)  # Occupied cell