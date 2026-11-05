"""Protocol-level tests for the Caro game implementation."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() executes correctly and returns expected final state."""
    final_game = run_demo()
    
    # Verify the final game state is as expected
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the move history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    assert history[8].player == Player.X  # Last move should be by X (winning move)


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves to reach a win state
    moves = [(7, 7), (7, 6), (7, 8), (7, 5), (7, 9), (7, 4), (7, 10), (7, 3), (7, 11)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is now in a win state
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError before any other validation
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify the game state is unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test proper InvalidMoveError raises for out-of-bounds and occupied cell during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to play out-of-bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Play a valid move to occupy a cell
    game.move(7, 7)
    
    # Try to play on occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify the game state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_win() -> None:
    """Test canonical nine-move horizontal X win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves - no win should occur
    moves = [(7, 7), (7, 6), (7, 8), (7, 5), (7, 9), (7, 4), (7, 10), (7, 3)]
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify no win before 9th move
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        
    # Play the 9th move that results in a win
    game.move(7, 11)  # This should result in X winning
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to establish non-default state
    moves = [(7, 7), (7, 6), (7, 8), (7, 5), (7, 9)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify we're in progress with a history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    
    # Perform a reset
    game.reset()
    
    # Verify the reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    # Verify board is cleared
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None