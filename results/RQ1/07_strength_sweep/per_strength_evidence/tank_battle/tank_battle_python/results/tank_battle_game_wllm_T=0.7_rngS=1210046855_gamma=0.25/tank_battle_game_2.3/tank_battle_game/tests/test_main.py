"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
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
    
    # Verify that all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_collision_detection_basic():
    """Test the basic collision detection functionality."""
    # Create a collision detector
    collision = Collision()
    
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at the same position
    projectile = Projectile(position=(0.0, 0.0))
    
    # Check for collision - should be true since they're at the same position
    result = collision.detect(tank, projectile)
    assert result is True


def test_collision_detection_separate_positions():
    """Test collision detection when entities are at different positions."""
    # Create a collision detector
    collision = Collision()
    
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at a different position
    projectile = Projectile(position=(2.0, 2.0))
    
    # Check for collision - should be false since they're far apart
    result = collision.detect(tank, projectile)
    assert result is False


def test_state_update_game_over():
    """Test that the game state updates correctly when health reaches zero."""
    # Create a state manager
    state = State()
    
    # Set health to zero
    state.set_health(0)
    
    # Update the state
    state.update()
    
    # Check that game over flag is set
    assert state.is_game_over() is True


def test_state_update_normal_health():
    """Test that the game state doesn't set game over when health is positive."""
    # Create a state manager
    state = State()
    
    # Set health to a positive value
    state.set_health(50)
    
    # Update the state
    state.update()
    
    # Check that game over flag is not set
    assert state.is_game_over() is False


def test_runtime_wiring():
    """Test that the main components can be imported and used together."""
    # Import all necessary classes
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances of all classes
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify that all instances were created successfully
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)
    
    # Verify that the game's components are the same instances
    assert game.tank is tank
    assert game.projectile is projectile
    assert game.collision is collision
    assert game.state is state