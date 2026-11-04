"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly and validates
one small core rule from the game logic.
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


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(10.0, 10.0), direction=45.0)
    
    # Test that tank can be created with specified parameters
    assert tank._position == (10.0, 10.0)
    assert tank._direction == 45.0
    
    # Test that tank has move and fire methods
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement():
    """Test projectile movement functionality."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # Test that projectile can be created with specified parameters
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (1.0, 1.0)
    
    # Test that projectile has move and interact methods
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))
    
    # Test movement logic
    original_position = projectile._position
    projectile.move()
    expected_position = (original_position[0] + projectile._velocity[0],
                         original_position[1] + projectile._velocity[1])
    assert projectile._position == expected_position


def test_collision_detection():
    """Test collision detection functionality."""
    collision = Collision()
    
    # Test that collision object can be created
    assert isinstance(collision, Collision)
    
    # Test that collision has detect method
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))
    
    # Test that detect returns a boolean value
    result = collision.detect()
    assert isinstance(result, bool)


def test_game_state_management():
    """Test game state management functionality."""
    state = State()
    
    # Test that state object can be created
    assert isinstance(state, State)
    
    # Test that state has required methods
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')
    assert hasattr(state, 'set_state')
    assert hasattr(state, 'reset')
    assert callable(getattr(state, 'update'))
    assert callable(getattr(state, 'get_state'))
    assert callable(getattr(state, 'set_state'))
    assert callable(getattr(state, 'reset'))
    
    # Test initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["round"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Test state update
    state.update()
    updated_state = state.get_state()
    assert updated_state["round"] == 2  # Round should increment
    
    # Test state reset
    state.reset()
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["health"] == 100
    assert reset_state["round"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None


def test_main_function_runs_without_error():
    """Test that the main function runs without throwing an error."""
    from Main import main
    
    # This test ensures the main function executes successfully
    # It doesn't verify the exact behavior, just that it doesn't crash
    try:
        result = main()
        assert result == "Game started successfully"
    except Exception as e:
        pytest.fail(f"Main function raised an exception: {e}")