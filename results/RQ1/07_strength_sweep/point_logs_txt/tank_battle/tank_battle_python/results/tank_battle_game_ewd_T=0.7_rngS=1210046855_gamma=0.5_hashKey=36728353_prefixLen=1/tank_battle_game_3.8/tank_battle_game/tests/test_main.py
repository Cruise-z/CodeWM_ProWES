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
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile._position == (0.0, 0.0)
    assert projectile._direction == 0.0
    assert projectile._speed == 5.0


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert isinstance(state, State)
    expected_state = {
        'score': 0,
        'health': 100,
        'level': 1,
        'game_over': False
    }
    assert state.get_state() == expected_state


def test_collision_detection():
    """Test the collision detection logic with a simple case."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    collision = Collision()
    
    # Test collision when objects are close enough
    result = collision.detect(tank, projectile)
    assert result is True


def test_state_updates():
    """Test basic state update functionality."""
    state = State()
    
    # Test score increment
    state.increment_score(10)
    assert state.get_state()['score'] == 10
    
    # Test health update
    state.update_health(-20)
    assert state.get_state()['health'] == 80
    
    # Test setting game over
    state.set_game_over(True)
    assert state.is_game_over() is True
    
    # Test setting state
    new_state = {'score': 50, 'health': 75}
    state.set_state(new_state)
    assert state.get_state() == new_state


def test_game_run_method_exists():
    """Test that the Game.run() method exists and can be called."""
    game = Game()
    # Just verify the method exists and doesn't raise an exception
    try:
        game.run()
        assert True  # If we get here without exception, test passes
    except Exception:
        pytest.fail("Game.run() method raised an exception")


def test_runtime_wiring():
    """Test basic runtime wiring by creating all components and calling methods."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all components are created correctly
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)
    
    # Verify that game has the correct components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that the components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)