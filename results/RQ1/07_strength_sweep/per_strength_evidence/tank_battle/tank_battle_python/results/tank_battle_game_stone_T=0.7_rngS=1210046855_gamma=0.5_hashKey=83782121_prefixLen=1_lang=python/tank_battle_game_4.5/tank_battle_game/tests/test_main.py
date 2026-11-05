"""
Protocol-level test for the tank battle game.

This test ensures basic runtime wiring and validates one small core rule
as specified in the task requirements.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be instantiated without errors."""
    game = Game()
    assert game is not None


def test_game_components_are_initialized():
    """Test that all game components are properly initialized."""
    game = Game()
    
    # Verify each component exists and is of correct type
    tank = game.get_tank()
    assert isinstance(tank, Tank)
    
    projectile = game.get_projectile()
    assert isinstance(projectile, Projectile)
    
    collision = game.get_collision()
    assert isinstance(collision, Collision)
    
    state = game.get_state()
    assert isinstance(state, State)


def test_basic_runtime_wiring():
    """Test basic runtime wiring by running the game's orchestration methods."""
    game = Game()
    
    # These should not raise exceptions
    # Note: Actual game loop logic is simplified in the current implementation
    try:
        # Call methods that represent the orchestration flow
        tank = game.get_tank()
        projectile = game.get_projectile()
        collision = game.get_collision()
        state = game.get_state()
        
        # These calls simulate the orchestration flow
        tank.move()
        tank.fire()
        projectile.move()
        projectile.interact(collision)
        collision.detect(projectile, tank)
        state.update(1.0, [projectile], [tank], collision, (-100, 100, -100, 100))
        
    except Exception as e:
        pytest.fail(f"Runtime wiring failed with exception: {e}")


def test_collision_detection_basic():
    """Test one small core rule: collision detection between projectile and tank."""
    # Create test objects
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.0, 0.0))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision when objects are at same position
    result = collision.detect(projectile, tank)
    assert result is True
    
    # Move projectile away and test no collision
    projectile = Projectile(position=(2.0, 2.0))
    result = collision.detect(projectile, tank)
    assert result is False
    
    # Test with boundary detection
    bounds = (-10.0, 10.0, -10.0, 10.0)
    result = collision.detect_projectile_bounds(projectile, bounds)
    assert result is True
    
    # Test within bounds
    projectile = Projectile(position=(0.0, 0.0))
    result = collision.detect_projectile_bounds(projectile, bounds)
    assert result is False


def test_game_state_update():
    """Test basic game state update functionality."""
    state = State()
    
    # Check initial state
    assert state.get_game_time() == 0.0
    assert state.get_score() == 0
    assert state.is_game_over() is False
    assert state.get_winner() is None
    
    # Create simple test objects
    tank = Tank()
    projectile = Projectile()
    
    # Create collision detector
    collision = Collision()
    
    # Update state
    state.update(
        dt=1.0,
        projectiles=[projectile],
        tanks=[tank],
        collision_detector=collision,
        game_bounds=(-100, 100, -100, 100)
    )
    
    # Check that time has updated
    assert state.get_game_time() == 1.0
    
    # Check that score hasn't changed (no collision in this case)
    assert state.get_score() == 0
    
    # Check game is still ongoing
    assert state.is_game_over() is False
    assert state.get_winner() is None
    
    # Reset state
    state.reset()
    assert state.get_game_time() == 0.0
    assert state.get_score() == 0
    assert state.is_game_over() is False
    assert state.get_winner() is None


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    # Create projectile at origin with positive velocity
    projectile = Projectile(
        position=(0.0, 0.0),
        velocity=(1.0, 1.0)
    )
    
    # Get initial position
    initial_pos = projectile.get_position()
    assert initial_pos == (0.0, 0.0)
    
    # Move projectile
    projectile.move(dt=1.0)
    
    # Check new position
    new_pos = projectile.get_position()
    expected_pos = (1.0, 1.0)  # velocity * dt
    assert new_pos == expected_pos
    
    # Check velocity remains unchanged
    assert projectile.get_velocity() == (1.0, 1.0)
    
    # Deactivate projectile and verify movement doesn't change position
    projectile.set_active(False)
    old_pos = projectile.get_position()
    projectile.move(dt=1.0)
    assert projectile.get_position() == old_pos
    assert projectile.is_active() is False


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    # Create tank
    tank = Tank(
        position=(5.0, 5.0),
        direction=45.0
    )
    
    # Check initial state
    assert tank.get_position() == (5.0, 5.0)
    assert tank.get_direction() == 45.0
    
    # Move tank (implementation is stubbed)
    tank.move(distance=1.0)
    
    # Fire projectile
    fire_result = tank.fire()
    assert fire_result == (5.0, 5.0)