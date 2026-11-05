"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core collision detection logic functions as expected.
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
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0


def test_tank_initialization_with_custom_values():
    """Test that the Tank class can be initialized with custom values."""
    custom_position = (5.0, 10.0)
    custom_direction = 45.0
    tank = Tank(position=custom_position, direction=custom_direction)
    assert tank._position == custom_position
    assert tank._direction == custom_direction


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)


def test_projectile_initialization_with_custom_values():
    """Test that the Projectile class can be initialized with custom values."""
    custom_position = (3.0, 7.0)
    custom_velocity = (1.0, 2.0)
    projectile = Projectile(position=custom_position, velocity=custom_velocity)
    assert projectile._position == custom_position
    assert projectile._velocity == custom_velocity


def test_collision_detection_no_collision():
    """Test collision detection when there is no collision between tank and projectile."""
    collision = Collision()
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    
    result = collision.detect(tank_pos, proj_pos)
    assert result is False


def test_collision_detection_with_collision():
    """Test collision detection when there is a collision between tank and projectile."""
    collision = Collision()
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.5)
    
    result = collision.detect(tank_pos, proj_pos)
    assert result is True


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    expected_state = {
        "score": 0,
        "health": 100,
        "round": 1,
        "game_over": False
    }
    assert state.get_state() == expected_state


def test_state_update():
    """Test that the State class can update its internal state."""
    state = State()
    original_state = state.get_state()
    
    # Update some values
    new_state = {
        "score": 100,
        "health": 80,
        "round": 2
    }
    state.set_state(new_state)
    
    updated_state = state.get_state()
    assert updated_state["score"] == 100
    assert updated_state["health"] == 80
    assert updated_state["round"] == 2
    assert updated_state["game_over"] is False
    
    # Ensure original state wasn't modified
    assert original_state["score"] == 0
    assert original_state["health"] == 100
    assert original_state["round"] == 1
    assert original_state["game_over"] is False


def test_runtime_wiring():
    """Test that all modules can be imported and used together as expected."""
    # Import and instantiate all classes
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all instances exist
    assert game is not None
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None
    
    # Verify that methods exist (even if they're stubs)
    assert callable(tank.move)
    assert callable(tank.fire)
    assert callable(projectile.move)
    assert callable(projectile.interact)
    assert callable(collision.detect)
    assert callable(state.update)
    assert callable(state.get_state)
    assert callable(state.set_state)
    
    # Verify that the game can run without error (just calling methods)
    # This tests the orchestration layer
    try:
        # Call methods that would be called in the game loop
        tank.move()
        tank.fire()
        projectile.move()
        projectile.interact()
        collision.detect((0.0, 0.0), (0.5, 0.5))
        state.update()
        state.get_state()
        state.set_state({"score": 50})
        # If we reach here, all components worked together
        assert True
    except Exception as e:
        pytest.fail(f"Runtime wiring failed: {e}")