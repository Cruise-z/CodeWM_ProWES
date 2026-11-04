"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as required by the protocol specification.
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
    
    # Verify all components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank can move correctly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Verify position has changed
    assert tank._x == initial_x + 1.0
    assert tank._y == initial_y + 1.0


def test_tank_firing():
    """Test that the Tank can fire a projectile correctly."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify projectile was created and tank can't fire again
    assert isinstance(projectile, Projectile)
    assert not tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile moves correctly."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_x = projectile._x
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move()
    
    # Verify position has changed according to velocity
    assert projectile._x == initial_x + 5.0
    assert projectile._y == initial_y + 0.0


def test_collision_detection():
    """Test that the Collision system detects out-of-bounds projectiles."""
    collision = Collision()
    projectile = Projectile(101.0, 50.0)  # Out of bounds
    
    # Check if collision is detected
    result = collision.detect(projectile)
    
    assert result is True


def test_game_state_update():
    """Test that the State system updates correctly."""
    state = State()
    
    # Get initial data
    initial_data = state.get_data()
    
    # Update state
    state.update()
    
    # Verify data has been updated
    updated_data = state.get_data()
    
    assert updated_data["score"] == initial_data["score"] + 10
    assert updated_data["round"] == initial_data["round"] + 1


def test_runtime_wiring():
    """Test that all components work together in the game loop."""
    # Create game instance
    game = Game()
    
    # Verify all components exist and are of correct types
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Verify projectile is None initially
    assert game.projectile is None
    
    # Test that we can call methods without errors
    # This simulates what happens in the game loop
    game.tank.move()
    assert game.tank._x == 1.0
    assert game.tank._y == 1.0
    
    # Fire projectile
    projectile = game.tank.fire()
    assert projectile is not None
    assert game.projectile is projectile
    
    # Move projectile
    game.projectile.move()
    assert game.projectile._x == 5.0  # 0.0 + 5.0 velocity
    
    # Interact with environment
    game.projectile.interact()
    
    # Check for collision
    collision_result = game.collision.detect(game.projectile)
    assert collision_result is True
    
    # Update state when collision occurs
    game.state.update()
    assert game.state.get_data()["score"] == 10