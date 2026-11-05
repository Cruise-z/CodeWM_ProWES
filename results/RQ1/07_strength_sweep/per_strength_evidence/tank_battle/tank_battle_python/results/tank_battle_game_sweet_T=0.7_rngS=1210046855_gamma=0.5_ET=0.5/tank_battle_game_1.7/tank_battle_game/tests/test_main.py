"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule
are working correctly according to the protocol requirements.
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
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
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


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test case where no collision occurs
    result = collision.detect((0.0, 0.0), (2.0, 2.0))
    assert result is False
    
    # Test case where collision occurs
    result = collision.detect((0.0, 0.0), (0.5, 0.5))
    assert result is True


def test_state_update():
    """Test that state can be updated without errors."""
    state = State()
    state.update()
    # Should not raise any exceptions


def test_game_run_method_exists():
    """Test that Game has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_runtime_wiring():
    """Test basic runtime wiring by creating all components and calling methods."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all components are accessible through game
    assert game._tank is tank
    assert game._projectile is projectile
    assert game._collision is collision
    assert game._state is state
    
    # Verify that run method can be called without error
    # (Note: run() might not do anything meaningful in current implementation)
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Game.run() raised an exception")


def test_state_get_set():
    """Test state get and set functionality."""
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    assert isinstance(initial_state, dict)
    assert "score" in initial_state
    assert "health" in initial_state
    assert "level" in initial_state
    assert "game_over" in initial_state
    
    # Set new state
    new_state = {"score": 100, "health": 50, "level": 2, "game_over": True}
    state.set_state(new_state)
    
    # Verify state was updated
    updated_state = state.get_state()
    assert updated_state["score"] == 100
    assert updated_state["health"] == 50
    assert updated_state["level"] == 2
    assert updated_state["game_over"] is True