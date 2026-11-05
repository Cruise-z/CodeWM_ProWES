"""
Protocol test for the tank battle game.

This module contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized without errors."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized without errors."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized without errors."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_game_components_exist():
    """Test that Game has all required components."""
    game = Game()
    
    # Check that all expected components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_basic_functionality():
    """Test one small core rule: State update functionality."""
    state = State()
    
    # Verify initial state
    assert state.get_score() == 0
    assert state.get_round_number() == 1
    assert state.is_game_over() is False
    assert state.get_winner() is None
    
    # Update state
    state.update()
    
    # Verify state after update
    assert state.get_round_number() == 2
    # Game should not be over after round 2
    assert state.is_game_over() is False
    
    # Update more times to trigger game over condition
    for _ in range(9):  # 9 more updates to reach round 10
        state.update()
    
    # Verify game over condition
    assert state.is_game_over() is True
    # Winner should be "Player" since score is 0 (but we don't have scoring logic in this test)
    # For this simple test, we're mainly checking that the game over flag is set
    assert state.get_winner() is None  # No winner determined due to lack of scoring logic


def test_runtime_wiring():
    """Test basic runtime wiring by running the game methods."""
    game = Game()
    
    # These calls should not raise exceptions
    # Note: Since these are stub implementations, they won't do much
    # but we want to ensure they don't crash
    try:
        game.run()
        # If we get here without exception, the wiring is good
        assert True
    except Exception as e:
        pytest.fail(f"Runtime wiring failed: {e}")