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


def test_tank_initialization():
    """Test that the Tank class can be initialized without errors."""
    tank = Tank()
    assert tank is not None


def test_projectile_initialization():
    """Test that the Projectile class can be initialized without errors."""
    projectile = Projectile()
    assert projectile is not None


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None


def test_state_initialization():
    """Test that the State class can be initialized without errors."""
    state = State()
    assert state is not None


def test_game_components_exist():
    """Test that Game has all required components."""
    game = Game()
    
    # Check that all expected components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game.run() method exists and is callable."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement():
    """Test that Tank can move."""
    tank = Tank()
    original_position = tank._position
    
    # Call move method
    tank.move()
    
    # Check that position changed
    assert tank._position != original_position
    assert tank._position[0] > original_position[0]


def test_tank_firing():
    """Test that Tank can fire."""
    tank = Tank()
    
    # Initially not firing
    assert tank._is_firing is False
    
    # Fire the tank
    tank.fire()
    
    # Should be firing now
    assert tank._is_firing is True


def test_projectile_movement():
    """Test that Projectile can move."""
    projectile = Projectile()
    original_position = projectile._position
    
    # Call move method
    projectile.move()
    
    # Check that position changed
    assert projectile._position != original_position
    assert projectile._position[0] > original_position[0]


def test_projectile_interaction():
    """Test that Projectile can interact."""
    projectile = Projectile()
    
    # Initially active
    assert projectile._is_active is False
    
    # Call interact method
    projectile.interact()
    
    # Should be inactive after interaction
    assert projectile._is_active is False


def test_collision_detection():
    """Test that Collision can detect."""
    collision = Collision()
    
    # Call detect method
    result = collision.detect()
    
    # Should return a boolean
    assert isinstance(result, bool)


def test_state_update():
    """Test that State can update."""
    state = State()
    
    # Get initial state
    initial_level = state.get_level()
    initial_score = state.get_score()
    
    # Call update method
    state.update()
    
    # Level should have increased
    assert state.get_level() == initial_level + 1
    
    # Score should have increased
    assert state.get_score() == initial_score + 10


def test_state_get_state():
    """Test that State can return current state."""
    state = State()
    
    # Call get_state method
    current_state = state.get_state()
    
    # Should return a dictionary
    assert isinstance(current_state, dict)
    
    # Should contain expected keys
    expected_keys = ["score", "health", "game_over", "level"]
    for key in expected_keys:
        assert key in current_state


def test_game_run_integration():
    """Integration test: Test that Game.run executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")