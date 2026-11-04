"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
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
    
    # Verify that all components are properly initialized
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None


def test_tank_movement():
    """Test that the Tank can move correctly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_y = tank._y
    
    # Move the tank
    tank.move(distance=5.0)
    
    # Verify the tank moved correctly
    assert tank._y == initial_y + 5.0


def test_projectile_movement():
    """Test that the Projectile can move correctly when active."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, active=True)
    
    # Store initial position
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move(distance=3.0)
    
    # Verify the projectile moved correctly
    assert projectile._y == initial_y + 3.0


def test_projectile_inactive_movement():
    """Test that the Projectile does not move when inactive."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, active=False)
    
    # Store initial position
    initial_y = projectile._y
    
    # Try to move the projectile (should not move since it's inactive)
    projectile.move(distance=3.0)
    
    # Verify the projectile did not move
    assert projectile._y == initial_y


def test_collision_detection():
    """Test that collision detection works between projectile and tank."""
    # Create a tank at position (0, 0)
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Create a projectile at the same position
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, active=True)
    
    # Create collision detector
    collision = Collision()
    
    # Check for collision - should detect a collision since they're at the same position
    result = collision.detect(projectile, tank)
    
    # Verify collision was detected
    assert result is True


def test_game_state_update():
    """Test that the game state can be updated."""
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    
    # Update the state
    state.update()
    
    # Get updated state
    updated_state = state.get_state()
    
    # Verify that the state was updated
    assert updated_state['score'] == initial_state['score'] + 1
    assert updated_state['level'] == initial_state['level']
    assert updated_state['lives'] == initial_state['lives']
    assert updated_state['game_over'] == initial_state['game_over']


def test_game_run_method():
    """Test that the Game run method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_tank_firing():
    """Test that the Tank can fire a projectile correctly."""
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    projectile = Projectile()
    
    # Fire the projectile
    tank.fire(projectile)
    
    # Verify the projectile was set to active and positioned correctly
    assert projectile.is_active() is True
    assert projectile.get_position() == (10.0, 20.0)
    assert projectile.get_direction() == 45.0