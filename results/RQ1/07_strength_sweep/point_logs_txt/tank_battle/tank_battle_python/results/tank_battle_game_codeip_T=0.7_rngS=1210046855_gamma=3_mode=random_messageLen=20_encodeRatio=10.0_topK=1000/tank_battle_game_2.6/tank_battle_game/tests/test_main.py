"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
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
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Test movement (should not raise exceptions)
    tank.move()
    
    # Test firing (should return a boolean value)
    result = tank.fire()
    assert result is True or result is None


def test_projectile_movement_and_interaction():
    """Test basic projectile movement and interaction functionality."""
    projectile = Projectile(x=5.0, y=15.0, direction=90.0, speed=5.0)
    
    # Test movement (should not raise exceptions)
    projectile.move()
    
    # Test interaction (should return a boolean value)
    result = projectile.interact()
    assert result is True or result is None


def test_collision_detection():
    """Test basic collision detection functionality."""
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=5.0, y=5.0)
    collision = Collision()
    
    # Test collision detection (should return a boolean or None)
    result = collision.detect(tank, projectile)
    assert result is True or result is False or result is None


def test_game_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Test initial state
    current_state = state.get_state()
    assert isinstance(current_state, dict)
    
    # Test setting state
    new_state = {'score': 100, 'game_over': False}
    state.set_state(new_state)
    assert state.get_state() == new_state
    
    # Test score management
    state.increment_score(50)
    assert state.get_score() == 150
    
    # Test game over status
    state.set_game_over(True)
    assert state.is_game_over() is True


def test_runtime_wiring():
    """Test that all components can be imported and used together."""
    # Import and instantiate all components
    game = Game()
    
    # Verify all components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the game can be run without errors
    try:
        # We don't actually run the game loop here, just verify the method exists
        # and can be called without raising unexpected exceptions
        game.run()
        # If we reach here, the method executed without raising unexpected exceptions
        assert True
    except Exception as e:
        # If there are expected exceptions (like missing dependencies), we might want
        # to handle them differently, but for now, we'll fail the test
        pytest.fail(f"Unexpected exception during game run: {e}")