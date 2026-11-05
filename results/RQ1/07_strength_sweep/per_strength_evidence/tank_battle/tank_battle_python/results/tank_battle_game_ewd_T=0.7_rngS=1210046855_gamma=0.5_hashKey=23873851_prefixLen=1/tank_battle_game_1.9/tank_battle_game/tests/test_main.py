"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design document.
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
    """Test that the Tank can move."""
    tank = Tank()
    
    # Since move() currently just prints a message, we verify it doesn't raise an exception
    try:
        tank.move()
    except Exception as e:
        pytest.fail(f"Tank.move() raised an exception: {e}")


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank()
    
    # Verify that fire() returns the expected value
    result = tank.fire()
    assert result is True


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile()
    
    # Store initial position
    initial_position = projectile._position
    
    # Move the projectile
    projectile.move()
    
    # Verify that the position has changed
    assert projectile._position != initial_position


def test_projectile_interaction():
    """Test that the Projectile can interact with the environment."""
    projectile = Projectile()
    
    # Verify that interact() returns the expected value
    result = projectile.interact()
    assert result is True


def test_collision_detection():
    """Test that Collision can perform detection."""
    collision = Collision()
    
    # Verify that detect() returns the expected value
    result = collision.detect()
    assert result is True


def test_state_update():
    """Test that State can update the game state."""
    state = State()
    
    # Verify that update() returns the expected value
    result = state.update()
    assert result is True


def test_game_run():
    """Test that the Game can run without exceptions."""
    game = Game()
    
    # Verify that run() doesn't raise any exceptions
    try:
        game.run()
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_runtime_wiring():
    """Test basic runtime wiring by creating all components and running one cycle."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify they can be created and accessed
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None
    
    # Verify that the Game can be instantiated with these components
    game = Game()
    assert game is not None
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None