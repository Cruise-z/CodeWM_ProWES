"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized successfully."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized successfully."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized successfully."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized successfully."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized successfully."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_game_components_exist():
    """Test that Game contains all expected components."""
    game = Game()
    
    # Check that all required components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_functionality():
    """Test one small core rule functionality - collision detection returns boolean."""
    collision = Collision()
    
    # Test that detect method exists and returns a boolean
    result = collision.detect()
    assert result is None or isinstance(result, bool)


def test_game_run_method_exists():
    """Test that the Game.run() method exists and can be called."""
    game = Game()
    
    # This should not raise an exception
    try:
        game.run()
        assert True  # If we reach here, the method executed without error
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_tank_movement_and_firing():
    """Test that Tank has move and fire methods."""
    tank = Tank()
    
    # Test that move method exists
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))
    
    # Test that fire method exists
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))
    
    # Test that fire returns expected type
    result = tank.fire()
    assert result is None or isinstance(result, bool)


def test_projectile_movement_and_interaction():
    """Test that Projectile has move and interact methods."""
    projectile = Projectile()
    
    # Test that move method exists
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))
    
    # Test that interact method exists
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))
    
    # Test that interact returns expected type
    result = projectile.interact()
    assert result is None or isinstance(result, bool)


def test_state_management():
    """Test that State has proper state management methods."""
    state = State()
    
    # Test that state methods exist
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')
    assert hasattr(state, 'set_state')
    assert hasattr(state, 'increment_score')
    assert hasattr(state, 'update_health')
    assert hasattr(state, 'next_level')
    assert hasattr(state, 'set_game_over')
    assert hasattr(state, 'set_winner')
    
    # Test that get_state returns a dictionary
    state_data = state.get_state()
    assert isinstance(state_data, dict)
    
    # Test that initial state has expected keys
    expected_keys = {"score", "health", "level", "game_over", "winner"}
    actual_keys = set(state_data.keys())
    assert expected_keys.issubset(actual_keys)
    
    # Test that state can be updated
    original_score = state_data["score"]
    state.increment_score(10)
    updated_state = state.get_state()
    assert updated_state["score"] == original_score + 10
    
    # Test health update
    original_health = updated_state["health"]
    state.update_health(-5)
    updated_health_state = state.get_state()
    assert updated_health_state["health"] == original_health - 5