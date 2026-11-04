"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the main game components can be imported and instantiated properly,
and that the core game logic flows through the system as expected.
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
    
    # Verify that all required components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Verify position changed
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(distance=1.0)
    
    # Verify position changed
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_collision_detection():
    """Test that the Collision can detect collisions."""
    collision = Collision()
    
    # Test that collision detection returns expected type
    result = collision.detect()
    assert result is True


def test_state_update():
    """Test that the State can update."""
    state = State()
    
    # Test that state update returns expected type
    result = state.update()
    assert result is True


def test_game_run_flow():
    """Test that the main game flow executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    # We're testing the orchestration flow here
    try:
        # Call each method in the order they appear in the run() method
        game.tank.move()
        game.tank.fire()
        game.projectile.move()
        game.projectile.interact()
        game.collision.detect()
        game.state.update()
        # If we reach here, the flow worked
        assert True
    except Exception as e:
        pytest.fail(f"Game run flow failed with exception: {e}")