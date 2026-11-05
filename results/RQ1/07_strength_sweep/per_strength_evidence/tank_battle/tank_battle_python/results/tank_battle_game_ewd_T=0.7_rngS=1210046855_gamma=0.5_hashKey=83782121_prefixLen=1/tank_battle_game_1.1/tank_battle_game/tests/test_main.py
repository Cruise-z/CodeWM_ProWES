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
    tank.move(distance=1.0)
    
    # Verify position changed as expected
    assert tank._x == initial_x + 0.1
    assert tank._y == initial_y + 0.1


def test_projectile_movement():
    """Test that the Projectile class can move correctly."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=1.0)
    
    # Store initial position
    initial_x = projectile._x
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move(distance=1.0)
    
    # Verify position changed as expected
    assert projectile._x == initial_x + 0.1
    assert projectile._y == initial_y + 0.1


def test_collision_detection():
    """Test that the Collision class can detect collisions correctly."""
    collision = Collision()
    
    # Test case 1: Collision within threshold
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.5)
    result = collision.detect(tank_pos, proj_pos, collision_threshold=1.0)
    assert result is True
    
    # Test case 2: No collision beyond threshold
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    result = collision.detect(tank_pos, proj_pos, collision_threshold=1.0)
    assert result is False


def test_state_update():
    """Test that the State class can update game state correctly."""
    state = State()
    
    # Check initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["round"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Update state with collision event
    state.update(event="collision")
    
    # Check updated state
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["round"] == 1
    assert updated_state["game_over"] is False
    assert updated_state["winner"] is None
    
    # Reset state
    state.reset()
    
    # Check reset state
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["round"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")