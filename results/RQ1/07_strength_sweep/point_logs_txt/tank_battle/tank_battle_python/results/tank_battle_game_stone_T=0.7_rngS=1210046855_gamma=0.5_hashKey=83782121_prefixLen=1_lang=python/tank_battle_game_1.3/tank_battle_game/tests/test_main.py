"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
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
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_initialization():
    """Test that the Tank class initializes with correct default values."""
    tank = Tank()
    
    # Verify default position
    assert tank._position == (0.0, 0.0)
    
    # Verify default firing state
    assert tank._is_firing is False


def test_projectile_initialization():
    """Test that the Projectile class initializes with correct default values."""
    projectile = Projectile()
    
    # Verify default position
    assert projectile._position == (0.0, 0.0)
    
    # Verify default active state
    assert projectile._is_active is False


def test_collision_initialization():
    """Test that the Collision class initializes with correct default values."""
    collision = Collision()
    
    # Verify default collision threshold
    assert collision._collision_threshold == 1.0


def test_state_initialization():
    """Test that the State class initializes with correct default values."""
    state = State()
    
    # Verify default score
    assert state._score == 0
    
    # Verify default health
    assert state._health == 100
    
    # Verify default game status
    assert state._game_status == "running"
    
    # Verify default round number
    assert state._round_number == 1


def test_collision_detection():
    """Test the collision detection logic with known inputs."""
    collision = Collision()
    
    # Test case 1: Collision at exact same position
    result = collision.detect((0.0, 0.0), (0.0, 0.0))
    assert result is True
    
    # Test case 2: No collision when beyond threshold
    result = collision.detect((0.0, 0.0), (2.0, 0.0))
    assert result is False
    
    # Test case 3: Collision when exactly at threshold
    result = collision.detect((0.0, 0.0), (1.0, 0.0))
    assert result is True


def test_state_get_state():
    """Test that the state getter returns correct dictionary."""
    state = State()
    
    expected_state = {
        "score": 0,
        "health": 100,
        "game_status": "running",
        "round_number": 1
    }
    
    actual_state = state.get_state()
    assert actual_state == expected_state


def test_game_run_method_exists():
    """Test that the Game class has a run method that can be called."""
    game = Game()
    
    # This should not raise an exception
    try:
        game.run()
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_runtime_wiring():
    """Test basic runtime wiring by creating all components and calling their methods."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify we can call methods without errors
    tank.move()
    tank.fire()
    
    projectile.move()
    projectile.interact()
    
    # Test collision detection with default values
    collision_result = collision.detect((0.0, 0.0), (0.0, 0.0))
    assert collision_result is True
    
    # Update state
    state.update()
    
    # Get state
    current_state = state.get_state()
    
    # Verify basic structure
    assert isinstance(current_state, dict)
    assert "score" in current_state
    assert "health" in current_state
    assert "game_status" in current_state
    assert "round_number" in current_state
    
    # Verify game run method exists and doesn't crash
    game.run()