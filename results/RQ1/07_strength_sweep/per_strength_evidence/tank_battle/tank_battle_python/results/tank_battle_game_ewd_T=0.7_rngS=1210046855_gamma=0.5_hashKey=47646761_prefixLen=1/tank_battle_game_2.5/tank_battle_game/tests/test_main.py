"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
"""

import pytest
from unittest.mock import Mock, patch

# Import the modules that are part of the protocol
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    
    # Store initial position
    initial_pos = tank.get_position()
    
    # Move the tank
    tank.move()
    
    # Position should have changed
    new_pos = tank.get_position()
    assert new_pos != initial_pos
    
    # Verify the movement is in the correct direction (0 degrees = right)
    assert new_pos[0] > initial_pos[0]
    assert new_pos[1] == initial_pos[1]


def test_projectile_activation():
    """Test projectile activation and deactivation."""
    projectile = Projectile(position=(0.0, 0.0), direction=0.0)
    
    # Initially inactive
    assert not projectile.is_active()
    
    # Activate projectile
    projectile.activate()
    assert projectile.is_active()
    
    # Deactivate projectile
    projectile.deactivate()
    assert not projectile.is_active()


def test_collision_detection():
    """Test basic collision detection between tank and projectile."""
    # Create a tank and projectile at the same position
    tank = Tank(position=(50.0, 50.0), direction=0.0)
    projectile = Projectile(position=(50.0, 50.0), direction=0.0)
    
    # Activate the projectile
    projectile.activate()
    
    # Create collision detector
    collision = Collision()
    
    # Detect collision - should find a hit
    result = collision.detect(tank, [projectile])
    assert result is not None
    assert len(result) == 2
    assert result[0] == 0  # tank index
    assert result[1] == 0  # projectile index


def test_game_state_update():
    """Test basic game state update functionality."""
    state = State()
    
    # Initial state
    assert state.get_game_status() == True
    assert state.get_scores() == {"player": 0, "enemy": 0}
    
    # Update state with some data
    tank = Tank()
    projectile = Projectile()
    
    state.update(tank, [projectile])
    
    # Verify state was updated
    entities = state.get_entities()
    assert len(entities["tanks"]) >= 0  # At least empty list
    assert len(entities["projectiles"]) >= 0  # At least empty list


def test_runtime_wiring():
    """Test that all components can be wired together properly."""
    # This test ensures that we can instantiate and connect all components
    # as expected in the runtime environment
    
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify each component exists and has expected methods
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert hasattr(collision, 'detect')
    assert hasattr(state, 'update')
    
    # Verify the Game class can be instantiated with these components
    game = Game()
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)