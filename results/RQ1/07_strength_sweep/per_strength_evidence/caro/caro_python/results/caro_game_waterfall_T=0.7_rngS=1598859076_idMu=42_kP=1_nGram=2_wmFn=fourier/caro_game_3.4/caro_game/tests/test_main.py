"""Automated tests for the Caro game main runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() executes the canonical sequence correctly."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly nine moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was by X at (7, 2)
    last_move = final_game.history()[-1]
    assert isinstance(last_move, Move)
    assert last_move.row == 7
    assert last_move.col == 2
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10)  # O
    game.move(7, 2)  # X - win
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    
def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds or occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move (negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (beyond size)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Make a valid first move
    game.move(7, 7)  # X
    
    # Test occupied position
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical nine-move sequence results in X win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Make first eight moves
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10),  # O
    ]
    
    # Check that no win occurs before ninth move
    for i, (r, c) in enumerate(moves):
        game.move(r, c)
        if i < 7:  # Before the ninth move
            assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move that causes the win
    game.move(7, 2)  # X - win
    
    # Verify win state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify move history
    expected_history = [
        Move(7, 6, Player.X),
        Move(7, 7, Player.O),
        Move(7, 5, Player.X),
        Move(7, 8, Player.O),
        Move(7, 4, Player.X),
        Move(7, 9, Player.O),
        Move(7, 3, Player.X),
        Move(7, 10, Player.O),
        Move(7, 2, Player.X),
    ]
    assert game.history() == expected_history


def test_reset_behavior() -> None:
    """Test that reset() restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    
    # Reset game
    game.reset()
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
            
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X