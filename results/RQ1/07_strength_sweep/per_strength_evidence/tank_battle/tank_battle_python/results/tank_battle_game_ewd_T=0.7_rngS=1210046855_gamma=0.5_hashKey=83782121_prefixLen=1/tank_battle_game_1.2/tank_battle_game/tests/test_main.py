"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly and validates
one small core rule from the game logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can move correctly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move(distance=5.0)
    
    # Verify the tank moved
    assert tank._x > initial_x
    assert tank._y > initial_y


def test_projectile_movement():
    """Test that the Projectile class can move correctly."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=2.0)
    
    # Store initial position
    initial_x = projectile._x
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move(distance=3.0)
    
    # Verify the projectile moved
    assert projectile._x > initial_x
    assert projectile._y > initial_y


def test_collision_detection():
    """Test that the Collision class can detect collisions correctly."""
    collision = Collision()
    
    # Test collision when objects are close
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.5)
    assert collision.detect(tank_pos, proj_pos, collision_threshold=1.0) is True
    
    # Test no collision when objects are far apart
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    assert collision.detect(tank_pos, proj_pos, collision_threshold=1.0) is False


def test_game_state_update():
    """Test that the State class can update game state correctly."""
    state = State()
    
    # Check initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["round"] == 1
    assert initial_state["game_over"] is False
    
    # Update state with a collision event
    state.update(event="collision")
    
    # Check updated state
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    
    # Reset state
    state.reset()
    
    # Check reset state
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["round"] == 1
    assert reset_state["game_over"] is False


def test_runtime_wiring():
    """Test that all game components work together as expected."""
    # Create game instance
    game = Game()
    
    # Verify that all components are accessible
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None
    
    # Verify method calls don't raise exceptions
    # These are just smoke tests to ensure basic functionality
    try:
        game._tank.move()
        game._tank.fire()
        game._projectile.move()
        game._projectile.interact()
        game._collision.detect((0.0, 0.0), (1.0, 1.0))
        game._state.update()
    except Exception as e:
        pytest.fail(f"Unexpected exception during component interaction: {e}")