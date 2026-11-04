"""
Protocol test for the tank battle game.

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
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify all components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Verify position changed
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_tank_firing():
    """Test that the Tank class can fire."""
    tank = Tank()
    
    # Fire the tank and verify result
    result = tank.fire()
    
    # Should return True for successful firing
    assert result is True


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(distance=1.0)
    
    # Verify position changed
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_projectile_interaction():
    """Test that the Projectile class can interact."""
    projectile = Projectile()
    
    # Interact and verify result
    result = projectile.interact()
    
    # Should return True for successful interaction
    assert result is True


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Detect collision and verify result
    result = collision.detect()
    
    # Should return True for collision detected
    assert result is True


def test_state_update():
    """Test that the State class can update game state."""
    state = State()
    
    # Update state and verify result
    result = state.update()
    
    # Should return True for successful update
    assert result is True


def test_game_run():
    """Test that the Game class can run without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If no exception, test passes
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")