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
    
    # Test with projectile at collision distance
    projectile = Projectile(position=(1.0, 0.0))
    result = collision.detect(projectile, tank)
    assert result is True


def test_projectile_movement():
    """Test that projectile movement works correctly."""
    # Create projectile at origin with horizontal velocity
    projectile = Projectile(position=(0.0, 0.0), velocity=(5.0, 0.0))
    
    # Move projectile for 1 second
    projectile.move(1.0)
    
    # Check new position
    expected_x = 5.0  # 0 + 5 * 1
    expected_y = 0.0  # 0 + 0 * 1
    actual_pos = projectile.get_position()
    
    assert actual_pos[0] == expected_x
    assert actual_pos[1] == expected_y


def test_state_update():
    """Test basic game state update functionality."""
    # Create test objects
    tank = Tank()
    projectile = Projectile(position=(0.0, 0.0))
    collision = Collision()
    state = State()
    
    # Update state
    state.update(1.0, [projectile], [tank], collision, (-100, 100, -100, 100))
    
    # Check that time has advanced
    assert state.get_game_time() == 1.0
    
    # Check that score hasn't changed (no collision occurred)
    assert state.get_score() == 0
    
    # Check that game isn't over yet
    assert state.is_game_over() is False


def test_game_state_reset():
    """Test that game state can be reset properly."""
    state = State()
    
    # Modify state
    state._score = 100
    state._game_time = 10.0
    state._game_over = True
    state._winner = "Test Player"
    
    # Reset state
    state.reset()
    
    # Check all values reset
    assert state.get_game_time() == 0.0
    assert state.get_score() == 0
    assert state.is_game_over() is False
    assert state.get_winner() is None