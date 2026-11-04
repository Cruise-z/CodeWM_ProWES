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
    assert game is not None
    assert isinstance(game, Game)


def test_game_components_exist():
    """Test that all required components are properly initialized in the Game class."""
    game = Game()
    
    # Verify that all expected components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that components are instances of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(position=(10.0, 10.0), direction=0.0)
    
    # Store initial position
    initial_pos = tank.position
    
    # Move forward
    tank.move(forward=True)
    
    # Position should have changed
    assert tank.position != initial_pos
    
    # Direction should remain unchanged
    assert tank.direction == 0.0


def test_tank_firing():
    """Test basic tank firing functionality."""
    tank = Tank(position=(0.0, 0.0), direction=45.0)
    
    # Fire projectile
    projectile_params = tank.fire()
    
    # Should return projectile parameters
    assert projectile_params is not None
    assert len(projectile_params) == 3
    
    # Check that parameters match tank's position and direction
    x, y, direction = projectile_params
    assert x == 0.0
    assert y == 0.0
    assert direction == 45.0


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(position=(10.0, 10.0), direction=0.0, speed=5.0)
    
    # Store initial position
    initial_pos = projectile.position
    
    # Activate and move projectile
    projectile.fire((10.0, 10.0), 0.0)
    projectile.move()
    
    # Position should have changed
    assert projectile.position != initial_pos
    assert projectile.active is True


def test_collision_detection():
    """Test basic collision detection functionality."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(10.0, 0.0))
    
    # Create collision detector
    collision = Collision()
    
    # Check for collision - should be false since distance > collision radius
    result = collision.detect(tank, projectile)
    assert result is False
    
    # Place projectile close enough to trigger collision
    projectile.fire((14.0, 0.0), 0.0)
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_updates():
    """Test basic game state update functionality."""
    state = State()
    
    # Initial state
    assert state.game_running is True
    assert state.scores == {"player": 0, "enemy": 0}
    assert state.round_number == 1
    assert state.game_over is False
    
    # Update state
    state.update()
    
    # State should remain unchanged for now
    assert state.game_running is True
    assert state.scores == {"player": 0, "enemy": 0}
    assert state.round_number == 1
    assert state.game_over is False


def test_game_run_method_exists():
    """Test that the Game.run method exists and can be called."""
    game = Game()
    
    # This should not raise an exception
    # Note: The run method contains a break statement for testing,
    # so it will exit immediately
    try:
        game.run()
    except Exception as e:
        # If an exception occurs, it should be related to the break condition
        # rather than a missing method or attribute error
        assert "break" in str(e) or "StopIteration" in str(e) or "SystemExit" in str(e)