"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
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
    assert hasattr(game, '_tank')
    assert isinstance(game._tank, Tank)
    
    assert hasattr(game, '_projectile')
    assert isinstance(game._projectile, Projectile)
    
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    assert hasattr(game, '_state')
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    
    # Store initial position
    initial_position = tank.get_position()
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Position should have changed
    new_position = tank.get_position()
    assert new_position != initial_position


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # Store initial position
    initial_position = projectile.get_position()
    
    # Move the projectile
    projectile.move(time_delta=1.0)
    
    # Position should have changed
    new_position = projectile.get_position()
    assert new_position != initial_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    projectile = Projectile(position=(0.5, 0.5), velocity=(0.0, 0.0))
    
    collision = Collision(collision_threshold=1.0)
    
    # Should detect collision since distance is less than threshold
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_update():
    """Test basic game state update functionality."""
    state = State(score=0, game_over=False)
    
    # Initial state
    assert state.get_score() == 0
    assert state.is_game_over() is False
    
    # Update with collision detected
    state.update(collision_detected=True)
    
    # Score should have increased
    assert state.get_score() == 10
    
    # Game should not be over yet
    assert state.is_game_over() is False


def test_runtime_wiring():
    """Test that the main game components can work together."""
    # Create all components
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    projectile = Projectile(position=(1.0, 1.0), velocity=(0.0, 0.0))
    collision = Collision(collision_threshold=2.0)
    state = State()
    
    # Test that they can be instantiated and accessed
    assert tank.get_position() == (0.0, 0.0)
    assert projectile.get_position() == (1.0, 1.0)
    assert collision.get_collision_threshold() == 2.0
    assert state.get_score() == 0
    
    # Test collision detection
    collision_result = collision.detect(tank, projectile)
    assert collision_result is True  # Distance is sqrt(2) ≈ 1.41 < 2.0
    
    # Test state update
    state.update(collision_result)
    assert state.get_score() == 10