"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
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
    assert game is not None


def test_tank_movement():
    """Test that Tank can move and update its position."""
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


def test_projectile_movement():
    """Test that Projectile can move and update its position."""
    projectile = Projectile(position=(0.0, 0.0), direction=0.0, speed=10.0)
    
    # Store initial position
    initial_pos = projectile.get_position()
    
    # Move the projectile
    projectile.move()
    
    # Position should have changed
    new_pos = projectile.get_position()
    assert new_pos != initial_pos
    
    # Verify the movement is in the correct direction (0 degrees = right)
    assert new_pos[0] > initial_pos[0]
    assert new_pos[1] == initial_pos[1]


def test_collision_detection():
    """Test that Collision can detect simple distance-based collisions."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    projectile = Projectile(position=(10.0, 0.0), direction=0.0, speed=10.0)
    
    collision = Collision()
    
    # Create a list of projectiles
    projectiles = [projectile]
    
    # Detect collision - should find a collision since distance is 10 which is less than threshold of 20
    result = collision.detect(tank, projectiles)
    
    # Expecting a collision to be detected
    assert result is not None
    assert len(result) == 2
    assert result[0] == 0  # Tank index
    assert result[1] == 0  # Projectile index


def test_state_management():
    """Test that State can manage basic game state."""
    state = State()
    
    # Initial state
    assert state.is_running() is True
    assert state.get_score() == 0
    assert state.is_game_over() is False
    
    # Update state
    state.update()
    
    # State should remain unchanged after update in this simple implementation
    assert state.is_running() is True
    assert state.get_score() == 0
    assert state.is_game_over() is False
    
    # Set game over
    state.set_game_over()
    
    # State should reflect game over
    assert state.is_running() is False
    assert state.is_game_over() is True


def test_runtime_wiring():
    """Test that all components can work together as expected in the runtime."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify they can be created
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None
    
    # Test basic functionality
    tank.move()
    projectile.move()
    
    # Verify positions changed
    assert tank.get_position() != (0.0, 0.0)
    assert projectile.get_position() != (0.0, 0.0)
    
    # Test collision detection with empty projectiles list
    result = collision.detect(tank, [])
    assert result is None
    
    # Test state update
    state.update()
    assert state.is_running() is True