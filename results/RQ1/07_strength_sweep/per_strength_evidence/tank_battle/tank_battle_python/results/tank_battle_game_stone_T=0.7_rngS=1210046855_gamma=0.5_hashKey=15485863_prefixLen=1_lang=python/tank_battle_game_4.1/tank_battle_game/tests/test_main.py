"""
Protocol test for the tank battle game.

This file contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game implementation.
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
    
    # Verify that all expected components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move without errors."""
    tank = Tank()
    
    # The move method should not raise any exceptions
    try:
        tank.move()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Tank.move() raised an exception: {e}")


def test_tank_firing():
    """Test that the Tank class can fire without errors."""
    tank = Tank()
    
    # The fire method should not raise any exceptions
    try:
        tank.fire()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Tank.fire() raised an exception: {e}")


def test_projectile_movement():
    """Test that the Projectile class can move without errors."""
    projectile = Projectile()
    
    # The move method should not raise any exceptions
    try:
        projectile.move()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Projectile.move() raised an exception: {e}")


def test_projectile_interaction():
    """Test that the Projectile class can interact without errors."""
    projectile = Projectile()
    
    # The interact method should not raise any exceptions
    try:
        projectile.interact()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Projectile.interact() raised an exception: {e}")


def test_collision_detection():
    """Test that the Collision class can detect collisions without errors."""
    collision = Collision()
    
    # The detect method should not raise any exceptions
    try:
        result = collision.detect((0.0, 0.0), (1.0, 1.0))
        assert isinstance(result, bool)
    except Exception as e:
        pytest.fail(f"Collision.detect() raised an exception: {e}")


def test_state_updates():
    """Test that the State class can update without errors."""
    state = State()
    
    # The update method should not raise any exceptions
    try:
        state.update()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"State.update() raised an exception: {e}")


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    
    # The run method should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_collision_detection_with_actual_positions():
    """Test collision detection with actual positions to verify core logic."""
    collision = Collision()
    
    # Test case where objects are close enough to collide
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.5)
    result = collision.detect(tank_pos, proj_pos, collision_threshold=1.0)
    assert result is True
    
    # Test case where objects are too far apart to collide
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    result = collision.detect(tank_pos, proj_pos, collision_threshold=1.0)
    assert result is False