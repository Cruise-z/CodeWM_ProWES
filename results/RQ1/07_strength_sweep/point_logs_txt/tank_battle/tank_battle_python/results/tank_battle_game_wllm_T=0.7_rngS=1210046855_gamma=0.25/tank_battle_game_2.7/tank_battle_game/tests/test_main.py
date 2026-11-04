"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly
and verifies one small core rule from the game logic.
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


def test_collision_detection_far_apart():
    """Test collision detection when entities are far apart."""
    # Create a collision detector
    collision = Collision()
    
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at position (2, 2)
    projectile = Projectile(position=(2.0, 2.0))
    
    # Check for collision - should be false since they're 2 units apart
    result = collision.detect(tank, projectile)
    assert result is False


def test_state_update_game_over():
    """Test that the game state updates correctly when health reaches zero."""
    # Create a state manager
    state = State()
    
    # Set health to 0 to trigger game over
    state.set_health(0)
    
    # Update the state
    state.update()
    
    # Check that game over flag is set
    assert state.is_game_over() is True


def test_state_update_normal():
    """Test that the game state updates correctly when health is positive."""
    # Create a state manager
    state = State()
    
    # Set health to 50 (positive)
    state.set_health(50)
    
    # Update the state
    state.update()
    
    # Check that game over flag is not set
    assert state.is_game_over() is False


def test_game_components_interaction():
    """Test that the game components can be accessed and used together."""
    # Create the game
    game = Game()
    
    # Access components and verify they exist
    tank = game.tank
    projectile = game.projectile
    collision = game.collision
    state = game.state
    
    # Verify types
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Test that we can call methods without errors
    # These don't do anything in the current implementation but shouldn't crash
    tank.move()
    tank.fire()
    projectile.move()
    projectile.interact()
    
    # Test collision detection with default positions
    collision_result = collision.detect(tank, projectile)
    assert isinstance(collision_result, bool)
    
    # Update state
    state.update()
    
    # Check that state data can be retrieved
    game_data = state.game_data
    assert isinstance(game_data, dict)
    assert "score" in game_data
    assert "health" in game_data
    assert "level" in game_data
    assert "game_over" in game_data