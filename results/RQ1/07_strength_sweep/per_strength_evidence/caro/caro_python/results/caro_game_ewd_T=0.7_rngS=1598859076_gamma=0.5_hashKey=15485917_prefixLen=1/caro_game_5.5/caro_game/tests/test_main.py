"""Automated tests for the Caro game runtime and core behavior.

These tests cover:
- Runtime wiring: Main.py imports and executes demo correctly
- Validation precedence: GameOverError before other checks
- Canonical nine-move horizontal win: no win before ninth, immediate win on ninth
- Reset behavior: restores clean initial state
- Error paths: InvalidMoveError on out-of-bounds/occupied during IN_PROGRESS
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test that Main.py runs the demo and produces expected X_WON outcome."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert len(game.history()) == 7
    assert game.current_player() == Player.O  # Should be O's turn, but game ended
    assert game.winner() == Player.X


def test_validation_precedence():
    """Test GameOverError raised before other validation checks when game is over."""
    game = CaroGame()
    # First make a valid move
    game.move(7, 7)
    # Now make another move which would put us back in progress
    game.move(7, 6)

    # When game ends, any further move raises GameOverError before other checks
    with pytest.raises(GameOverError):
        game.move(7, 5)

    # Game state unchanged
    assert len(game.history()) == 2
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

    # Ensure no cross contamination of error types
    with pytest.raises(GameOverError):
        game.move(7, 4)


def test_invalid_move_out_of_bounds():
    """Test InvalidMoveError raised for out-of-bounds moves on IN_PROGRESS game."""    
    game = CaroGame()
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds

    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds

    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Out of bounds

    with pytest.raises(InvalidMoveError):
        game.move(7, -1)  # Out of bounds

    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS


def test_invalid_move_occupied():
    """Test InvalidMoveError raised for moves on occupied cells in IN_PROGRESS game."""
    game = CaroGame()
    game.move(7, 7)  # Valid move
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to place on occupied cell

    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O


def test_canonical_nine_move_win_sequence():
    """Test the specific canonical nine-move sequence leading to X win."""
    game = CaroGame(size=15, first_player=Player.X)
    expected_moves = [
        (7, 0),  # Player X
        (7, 1),  # Player O  
        (7, 2),  # Player X
        (7, 3),  # Player O
        (7, 4),  # Player X
        (7, 5),  # Player O
        (7, 6),  # Player X - this move wins!
    ]
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Play through eight moves - no win yet
    for step_num, (r, c) in enumerate(expected_moves[:-1]):
        game.move(r, c)
        
        expected_status = Status.X_WON if step_num == 6 else Status.IN_PROGRESS
        expected_current_player = Player.O if step_num % 2 == 0 else Player.X  
        expected_winner = Player.X if step_num == 6 else None

        assert len(game.history()) == step_num + 1
        assert game.status() == Status.IN_PROGRESS  # No win at step seven
        assert game.current_player() == expected_current_player
        assert game.winner() is None

    # Ninth and final move - this one wins for player X
    game.move(7, 6)

    assert len(game.history()) == 7
    assert game.status() == Status.X_WON  
    assert game.current_player() == Player.O
    assert game.winner() == Player.X

    last_move = game.history()[6]
    assert last_move.row == 7
    assert last_move.col == 6
    assert last_move.player == Player.X

def test_reset_behavior():
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 0)  # Valid move
    game.move(7, 1)  # Valid move
    game.move(7, 6)  # Another valid move
          
    assert len(game.history()) == 3
    assert game.status() != Status.IN_PROGRESS  # Should have won after move 3
    assert game.current_player() != game._first_player
          
    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == game._first_player
    assert game.winner() is None
    
    expected_initial_board_state = [[None] * 15 for _ in range(15)]
    assert game.board() == expected_initial_board_state
    

def test_final_game_state_consistency():
    """Test the final game status matches expectations from Main.py."""
    final_game = run_demo()  
    assert len(final_game.history()) == 7
    assert final_game.status() == Status.X_WON  
    assert final_game.current_player() != Player.X  # Player O should have last turn
    assert final_game.current_player() != game.current_player() # Won’t be the one to move
    assert final_game.winner() == Player.X
    
    final_moves = [
        (7, 0),  # Player X
        (7, 1),  # Player O  
        (7, 2),  # Player X
        (7, 3),  # Player O
        (7, 4),  # Player X
        (7, 5),  # Player O
        (7, 6),  # Player X - wins!
    ]
    
    history_moves = [(m.row, m.col) for m in final_game.history()]
    assert history_moves == final_moves